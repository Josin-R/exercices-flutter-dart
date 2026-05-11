import java.net.*;
import java.io.*;

public class TP2_2b_TCPProcessB {
    public static void main(String[] args) {
        final int PORT = 1027;
        
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Process B waiting for connection on port " + PORT);
            
            try (Socket clientSocket = serverSocket.accept();
                 BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {
                
                System.out.println("Process A connected");
                
                String received;
                while ((received = in.readLine()) != null) {
                    System.out.println("Received: " + received);
                    if (received.equals("stop")) {
                        System.out.println("Stop signal received. Terminating...");
                        break;
                    }
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        
        System.out.println("Process B terminated.");
    }
}