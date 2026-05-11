package TP3;
import java.net.*;
import java.io.*;
import java.util.*;

public class TP3_1b_TCPServer {
    private static List<PrintWriter> clients = new ArrayList<>();
    private static final int PORT = 1027;
    
    public static void main(String[] args) {
        System.out.println("TCP Server started on port " + PORT);
        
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
    
    static class ClientHandler implements Runnable {
        private Socket socket;
        private PrintWriter out;
        private BufferedReader in;
        
        public ClientHandler(Socket socket) {
            this.socket = socket;
        }
        
        @Override
        public void run() {
            try {
                in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(socket.getOutputStream(), true);
                
                synchronized (clients) {
                    clients.add(out);
                }
                
                String message;
                while ((message = in.readLine()) != null) {
                    System.out.println("Broadcasting: " + message);
                    
                    synchronized (clients) {
                        for (PrintWriter client : clients) {
                            client.println(message);
                        }
                    }
                    
                    if (message.equalsIgnoreCase("quit")) {
                        break;
                    }
                }
            } catch (IOException e) {
                System.err.println("Client disconnected: " + e.getMessage());
            } finally {
                synchronized (clients) {
                    clients.remove(out);
                }
                try {
                    socket.close();
                } catch (IOException e) {
                    System.err.println("Error closing socket: " + e.getMessage());
                }
                System.out.println("Client removed. Active clients: " + clients.size());
            }
        }
    }
}
