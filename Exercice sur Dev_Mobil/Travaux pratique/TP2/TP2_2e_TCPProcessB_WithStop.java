import java.net.*;
import java.io.*;

public class TP2_2e_TCPProcessB_WithStop {
    private static volatile boolean running = true;
    
    public static void main(String[] args) {
        final int PORT = 1027;
        
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Process B waiting for connection on port " + PORT);
            
            try (Socket clientSocket = serverSocket.accept();
                 BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                 PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                 BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in))) {
                
                System.out.println("Process A connected");
                System.out.println("Enter 'stop' to terminate the connection:");
                
                // Thread for receiving from A
                Thread receiverThread = new Thread(() -> {
                    try {
                        String received;
                        while (running && (received = in.readLine()) != null) {
                            System.out.println("Received from A: " + received);
                        }
                    } catch (IOException e) {
                        if (running) {
                            System.err.println("Connection lost: " + e.getMessage());
                        }
                    }
                });
                
                // Main thread for reading user input (stop command)
                receiverThread.start();
                
                String input;
                while (running && (input = stdin.readLine()) != null) {
                    if (input.equals("stop")) {
                        System.out.println("Stop command received. Terminating connection...");
                        out.println("stop");
                        running = false;
                        break;
                    }
                    out.println("Server says: " + input);
                }
                
                receiverThread.join();
            }
            
        } catch (InterruptedException e) {
            System.err.println("Thread interrupted: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        
        System.out.println("Process B terminated.");
    }
}