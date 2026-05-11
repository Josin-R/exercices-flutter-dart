package TP4;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class TP4_4_ProxyClient {
    private static final int PROXY_PORT = 1026;
    
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java TP4_4_ProxyClient <proxy_server_ip>");
            return;
        }
        
        String proxyHost = args[0];
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Proxy Client - Connects to proxy server on port " + PROXY_PORT);
        System.out.println("\nAvailable commands:");
        System.out.println("  CHECK:<hostname>  - Check if a specific host is active");
        System.out.println("  SCAN:<base_ip>:<count> - Scan a range of hosts");
        System.out.println("  quit - Exit the application");
        
        while (true) {
            System.out.print("\nEnter command: ");
            String command = scanner.nextLine();
            
            if (command.equalsIgnoreCase("quit")) {
                break;
            }
            
            try (Socket socket = new Socket(proxyHost, PROXY_PORT);
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                
                out.println(command);
                String response = in.readLine();
                
                if (response != null) {
                    displayResponse(response);
                }
                
            } catch (ConnectException e) {
                System.err.println("Error: Cannot connect to proxy server at " + proxyHost);
            } catch (UnknownHostException e) {
                System.err.println("Unknown proxy host: " + e.getMessage());
            } catch (IOException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
        
        scanner.close();
        System.out.println("Proxy Client terminated.");
    }
    
    private static void displayResponse(String response) {
        System.out.println("\n=== Server Response ===");
        
        if (response.startsWith("ACTIVE:")) {
            String[] parts = response.split(":");
            System.out.println("Status: ACTIVE");
            System.out.println("Hostname: " + parts[1]);
            System.out.println("IP Address: " + parts[2]);
        } 
        else if (response.startsWith("INACTIVE:")) {
            String[] parts = response.split(":");
            System.out.println("Status: INACTIVE");
            System.out.println("Hostname: " + parts[1]);
            System.out.println("Reason: " + parts[2]);
        }
        else if (response.startsWith("UNKNOWN:")) {
            String[] parts = response.split(":");
            System.out.println("Status: UNKNOWN HOST");
            System.out.println("Hostname: " + parts[1]);
            System.out.println("Reason: " + parts[2]);
        }
        else if (response.startsWith("SCAN_RESULTS:")) {
            System.out.println("Scan Results:");
            String results = response.substring(13);
            String[] hosts = results.split("\\[");
            for (String host : hosts) {
                if (!host.isEmpty()) {
                    String clean = host.replace("]", "");
                    String[] info = clean.split(":");
                    System.out.println("  " + info[0] + " - " + info[1]);
                }
            }
        }
        else if (response.startsWith("ERROR:")) {
            System.out.println("Error: " + response.substring(6));
        }
        else {
            System.out.println(response);
        }
        
        System.out.println("======================\n");
    }
}
