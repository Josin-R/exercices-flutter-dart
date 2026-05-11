package TP4;

import java.net.*;
import java.io.*;
import java.util.Date;

public class TP4_2a_ServerHeartbeat {
    private static final int PORT = 1027;
    
    public static void main(String[] args) {
        System.out.println("Heartbeat Server started on port " + PORT);
        
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                System.out.println("Waiting for client connection...");
                
                try (Socket clientSocket = serverSocket.accept();
                     PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
                    
                    System.out.println("Client connected from: " + clientSocket.getInetAddress());
                    
                    Date now = new Date();
                    String message = "Server heartbeat - Local time: " + now.toString();
                    out.println(message);
                    System.out.println("Sent: " + message);
                }
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
}