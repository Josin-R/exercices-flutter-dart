import java.net.*;
import java.io.*;

public class TP2_2c_TCPProcessA_Remote {
    public static void main(String[] args) {
        final int PORT = 1027;
        
        if (args.length != 1) {
            System.out.println("Usage: java TP2_2c_TCPProcessA_Remote <server_ip>");
            return;
        }
        
        String serverHost = args[0];
        
        try (Socket socket = new Socket(serverHost, PORT);
             BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            
            System.out.println("Connected to Process B at " + serverHost);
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
            System.err.println("Error: Cannot connect to server at " + serverHost + ". Make sure Process B is running.");
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}