package TP3;

import java.io.IOException;
import java.net.*;

public class TP3_2_UDPServer {
    private static final int PORT = 9876;
    
    public static void main(String[] args) {
        System.out.println("UDP Server started on port " + PORT);
        
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            byte[] buffer = new byte[1024];
            
            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);
                
                String message = new String(packet.getData(), 0, packet.getLength());
                System.out.println("Received from " + packet.getAddress() + ":" + packet.getPort() 
                                 + " - " + message);
            }
        } catch (SocketException e) {
            System.err.println("Socket error: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("IO error: " + e.getMessage());
        }
    }
}
