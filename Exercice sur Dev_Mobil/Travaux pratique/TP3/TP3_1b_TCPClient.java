package TP3;
import java.net.*;
import java.io.*;

public class TP3_1b_TCPClient {
    public static void main(String[] args) {
        final int PORT = 1027;
        
        if (args.length != 1) {
            System.out.println("Usage: java TP3_1b_TCPClient <server_ip>");
            return;
        }
        
        String serverHost = args[0];
        
        try (Socket socket = new Socket(serverHost, PORT);
             BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            
            System.out.println("Connected to server at " + serverHost);
            System.out.println("Enter messages to send to all clients (type 'quit' to exit):");
            
            // Thread for receiving messages from server
            Thread receiverThread = new Thread(() -> {
                try {
                    String received;
                    while ((received = in.readLine()) != null) {
                        System.out.println("Server broadcast: " + received);
                    }
                } catch (IOException e) {
                    System.out.println("Disconnected from server.");
                }
            });
            
            receiverThread.start();
            
            String input;
            while ((input = stdin.readLine()) != null) {
                out.println(input);
                if (input.equalsIgnoreCase("quit")) {
                    System.out.println("Disconnecting...");
                    break;
                }
            }
            
        } catch (ConnectException e) {
            System.err.println("Error: Cannot connect to server at " + serverHost);
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}