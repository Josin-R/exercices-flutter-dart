import java.net.*;
import java.io.*;

public class TP2_2a_TCPProcessA {
    public static void main(String[] args) {
        final int PORT = 1027;
        
        try (Socket socket = new Socket("localhost", PORT);
             BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            
            System.out.println("Connected to Process B");
            System.out.println("Enter text (type 'stop' to terminate):");
            
            String input;
            while ((input = stdin.readLine()) != null) {
                out.println(input);
                if (input.equals("stop")) {
                    System.out.println("Sending stop signal...");
                    break;
                }
            }
            
            System.out.println("Process A terminated.");
            
        } catch (ConnectException e) {
            System.err.println("Error: Cannot connect to server. Make sure Process B is running.");
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}