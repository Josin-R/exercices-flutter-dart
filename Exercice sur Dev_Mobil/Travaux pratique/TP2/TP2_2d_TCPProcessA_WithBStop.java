import java.net.*;
import java.io.*;

public class TP2_2d_TCPProcessA_WithBStop {
    private static volatile boolean running = true;
    
    public static void main(String[] args) {
        final int PORT = 1027;
        
        try (Socket socket = new Socket("localhost", PORT);
             BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            
            System.out.println("Connected to Process B");
            System.out.println("Enter text to send to Process B:");
            
            // Thread for reading user input
            Thread senderThread = new Thread(() -> {
                try {
                    String input;
                    while (running && (input = stdin.readLine()) != null) {
                        out.println(input);
                    }
                } catch (IOException e) {
                    System.err.println("Error reading input: " + e.getMessage());
                }
            });
            
            // Thread for receiving messages from B
            Thread receiverThread = new Thread(() -> {
                try {
                    String received;
                    while (running && (received = in.readLine()) != null) {
                        if (received.equals("stop")) {
                            System.out.println("Process B requested termination.");
                            running = false;
                            break;
                        }
                        System.out.println("Received from B: " + received);
                    }
                } catch (IOException e) {
                    if (running) {
                        System.err.println("Connection lost: " + e.getMessage());
                    }
                }
            });
            
            senderThread.start();
            receiverThread.start();
            
            senderThread.join();
            receiverThread.join();
            
        } catch (InterruptedException e) {
            System.err.println("Thread interrupted: " + e.getMessage());
        } catch (ConnectException e) {
            System.err.println("Error: Cannot connect to server. Make sure Process B is running.");
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        
        System.out.println("Process A terminated.");
    }
}