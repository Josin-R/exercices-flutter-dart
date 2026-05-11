package TP4;

import java.net.*;
import java.util.Scanner;

public class TP4_1_AddressLookup {
    public static void main(String[] args) {
        try {
            InetAddress localHost = InetAddress.getLocalHost();
            System.out.println("Local machine address: " + localHost.getHostAddress());
            System.out.println("Local host name: " + localHost.getHostName());
            
            Scanner scanner = new Scanner(System.in);
            
            while (true) {
                System.out.print("\nEnter a hostname (type 'stop' to exit): ");
                String hostname = scanner.nextLine();
                
                if (hostname.equalsIgnoreCase("stop")) {
                    break;
                }
                
                try {
                    InetAddress[] addresses = InetAddress.getAllByName(hostname);
                    System.out.println("Address(es) for " + hostname + ":");
                    for (InetAddress addr : addresses) {
                        System.out.println("  - " + addr.getHostAddress());
                    }
                } catch (UnknownHostException e) {
                    System.out.println("Cannot resolve hostname: " + hostname);
                }
            }
            
            scanner.close();
            
        } catch (UnknownHostException e) {
            System.err.println("Cannot determine local host address: " + e.getMessage());
        }
        
        System.out.println("Application terminated.");
    }
}
