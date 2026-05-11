package TP4;

import java.net.*;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;

public class TP4_3_ServerPeriodic {
    private static final int PORT = 1027;
    private static List<ClientInfo> clients = new ArrayList<>();
    
    public static void main(String[] args) {
        System.out.println("Periodic Server started on port " + PORT);
        
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected: " + clientSocket.getInetAddress());
                
                ClientHandler handler = new ClientHandler(clientSocket);
                Thread thread = new Thread(handler);
                thread.start();
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
    
    static class ClientInfo {
        PrintWriter out;
        ScheduledFuture<?> future;
        
        ClientInfo(PrintWriter out, ScheduledFuture<?> future) {
            this.out = out;
            this.future = future;
        }
    }
    
    static class ClientHandler implements Runnable {
        private Socket socket;
        private ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        
        public ClientHandler(Socket socket) {
            this.socket = socket;
        }
        
        @Override
        public void run() {
            try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                
                // Send initial message
                out.println("Connected to periodic server. Sending periodic messages every 5 seconds.");
                
                // Schedule periodic messages
                ScheduledFuture<?> future = scheduler.scheduleAtFixedRate(() -> {
                    Date now = new Date();
                    out.println("Server heartbeat: " + now.toString());
                }, 0, 5, TimeUnit.SECONDS);
                
                synchronized (clients) {
                    clients.add(new ClientInfo(out, future));
                }
                
                // Wait for client to disconnect
                String message;
                while ((message = in.readLine()) != null) {
                    if (message.equalsIgnoreCase("quit")) {
                        System.out.println("Client requested disconnect: " + socket.getInetAddress());
                        break;
                    }
                    System.out.println("Received from client: " + message);
                }
                
            } catch (IOException e) {
                System.out.println("Client disconnected: " + socket.getInetAddress());
            } finally {
                scheduler.shutdown();
                try {
                    socket.close();
                } catch (IOException e) {
                    System.err.println("Error closing socket: " + e.getMessage());
                }
                
                synchronized (clients) {
                    clients.removeIf(info -> info.out.checkError());
                }
                System.out.println("Client removed. Active clients: " + clients.size());
            }
        }
    }
}
