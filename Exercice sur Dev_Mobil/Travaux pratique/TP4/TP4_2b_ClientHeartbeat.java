package TP4;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class TP4_2b_ClientHeartbeat {
    private static final int PORT = 1027;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter server IP address: ");
        String serverHost = scanner.nextLine();
        
        try (Socket socket = new Socket(serverHost, PORT);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            
            System.out.println("Connected to server at " + serverHost);
            
            String response = in.readLine();
            if (response != null) {
                System.out.println("Server response: " + response);
            }
            
            System.out.println("\nPart b: Scan network range? (y/n): ");
            String scanChoice = scanner.nextLine();
            
            if (scanChoice.equalsIgnoreCase("y")) {
                System.out.print("Enter base IP address (e.g., 192.168.1): ");
                String baseIp = scanner.nextLine();
                
                for (int i = 1; i <= 25; i++) {
                    String ip = baseIp + "." + i;
                    System.out.print("Checking " + ip + "... ");
                    
                    try (Socket scanSocket = new Socket(ip, PORT);
                         BufferedReader scanIn = new BufferedReader(new InputStreamReader(scanSocket.getInputStream()))) {
                        
                        String scanResponse = scanIn.readLine();
                        System.out.println("ACTIVE - " + scanResponse);
                        
                    } catch (ConnectException e) {
                        System.out.println("INACTIVE");
                    } catch (IOException e) {
                        System.out.println("INACTIVE");
                    }
                }
            }
            
        } catch (ConnectException e) {
            System.err.println("Error: Cannot connect to server at " + serverHost);
        } catch (UnknownHostException e) {
            System.err.println("Unknown host: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        
        scanner.close();
    }
}
