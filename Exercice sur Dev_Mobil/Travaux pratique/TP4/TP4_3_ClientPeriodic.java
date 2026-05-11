package TP4;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class TP4_3_ClientPeriodic {
    private static volatile boolean running = true;
    
    public static void main(String[] args) {
        final int PORT = 1027;
        
        if (args.length != 1) {
            System.out.println("Usage: java TP4_3_ClientPeriodic <server_ip>");
            return;
        }
        
        String serverHost = args[0];
        
        try (Socket socket = new Socket(serverHost, PORT);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner scanner = new Scanner(System.in)) {
            
            System.out.println("Connected to periodic server at " + serverHost);
            
            // Thread for receiving server messages
            Thread receiverThread = new Thread(() -> {
                try {
                    String received;
                    while (running && (received = in.readLine()) != null) {
                        System.out.println("[SERVER]: " + received);
                    }
                } catch (IOException e) {
                    if (running) {
                        System.err.println("Connection lost: " + e.getMessage());
                    }
                }
            });
            
            receiverThread.start();
            
            System.out.println("\nType 'quit' to disconnect and stop the server messages:");
            
            String input;
            while (running && (input = scanner.nextLine()) != null) {
                if (input.equalsIgnoreCase("quit")) {
                    out.println("quit");
                    running = false;
                    System.out.println("Disconnecting...");
                    break;
                }
                out.println(input);
            }
            
            receiverThread.join(2000);
            
        } catch (ConnectException e) {
            System.err.println("Error: Cannot connect to server at " + serverHost);
        } catch (UnknownHostException e) {
            System.err.println("Unknown host: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("Thread interrupted: " + e.getMessage());
        }
        
        System.out.println("Client terminated.");
    }
}
