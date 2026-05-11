package TP3;

import java.net.*;
import java.io.*;

public class TP3_2_UDPClient {
    private static final int PORT = 9876;
    
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java TP3_2_UDPClient <server_ip>");
            return;
        }
        
        String serverHost = args[0];
        
        try (DatagramSocket socket = new DatagramSocket();
             BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in))) {
            
            InetAddress serverAddress = InetAddress.getByName(serverHost);
            
            System.out.println("UDP Client connected to " + serverHost + ":" + PORT);
            System.out.println("Enter messages to send to server (Ctrl-C to quit):");
            
            String input;
            while ((input = stdin.readLine()) != null) {
                byte[] sendData = input.getBytes();
                DatagramPacket packet = new DatagramPacket(sendData, sendData.length, 
                                                           serverAddress, PORT);
                socket.send(packet);
                System.out.println("Sent: " + input);
            }
            
        } catch (UnknownHostException e) {
            System.err.println("Unknown host: " + e.getMessage());
        } catch (SocketException e) {
            System.err.println("Socket error: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("IO error: " + e.getMessage());
        }
    }
}
