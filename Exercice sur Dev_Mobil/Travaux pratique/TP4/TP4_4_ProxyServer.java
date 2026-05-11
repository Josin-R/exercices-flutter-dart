package TP4;

import java.net.*;
import java.io.*;
import java.util.concurrent.*;

public class TP4_4_ProxyServer {
    private static final int PORT = 1026;
    private static final int TIMEOUT = 3000;
    
    public static void main(String[] args) {
        System.out.println("Proxy Server started on port " + PORT);
        System.out.println("This server forwards requests to remote machines.");
        
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            ExecutorService pool = Executors.newCachedThreadPool();
            
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket.getInetAddress());
                pool.submit(new ProxyHandler(clientSocket));
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
    
    static class ProxyHandler implements Runnable {
        private Socket clientSocket;
        
        public ProxyHandler(Socket socket) {
            this.clientSocket = socket;
        }
        
        @Override
        public void run() {
            try (BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                 PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
                
                String request = in.readLine();
                if (request == null) return;
                
                System.out.println("Request from client: " + request);
                
                // Parse request format: "CHECK:<hostname>" or "SCAN:<base_ip>:<count>"
                String result = processRequest(request);
                out.println(result);
                System.out.println("Response sent to client: " + result);
                
            } catch (IOException e) {
                System.err.println("Error handling client: " + e.getMessage());
            } finally {
                try {
                    clientSocket.close();
                } catch (IOException e) {
                    System.err.println("Error closing client socket: " + e.getMessage());
                }
            }
        }
        
        private String processRequest(String request) {
            String[] parts = request.split(":");
            
            if (parts[0].equalsIgnoreCase("CHECK") && parts.length >= 2) {
                return checkHost(parts[1]);
            } 
            else if (parts[0].equalsIgnoreCase("SCAN") && parts.length >= 3) {
                return scanHosts(parts[1], Integer.parseInt(parts[2]));
            }
            else {
                return "ERROR: Invalid request format. Use 'CHECK:hostname' or 'SCAN:base_ip:count'";
            }
        }
        
        private String checkHost(String hostname) {
            try (Socket testSocket = new Socket()) {
                InetAddress address = InetAddress.getByName(hostname);
                testSocket.connect(new InetSocketAddress(address, 1027), TIMEOUT);
                return "ACTIVE:" + hostname + ":" + address.getHostAddress();
            } catch (UnknownHostException e) {
                return "UNKNOWN:" + hostname + ":Cannot resolve hostname";
            } catch (SocketTimeoutException e) {
                return "INACTIVE:" + hostname + ":Connection timeout";
            } catch (ConnectException e) {
                return "INACTIVE:" + hostname + ":Connection refused";
            } catch (IOException e) {
                return "INACTIVE:" + hostname + ":" + e.getMessage();
            }
        }
        
        private String scanHosts(String baseIp, int count) {
            StringBuilder result = new StringBuilder("SCAN_RESULTS:");
            
            for (int i = 1; i <= count; i++) {
                String ip = baseIp + "." + i;
                String status = checkHost(ip);
                
                String[] statusParts = status.split(":");
                if (statusParts[0].equals("ACTIVE")) {
                    result.append("[").append(ip).append(":ACTIVE]");
                } else {
                    result.append("[").append(ip).append(":INACTIVE]");
                }
                
                System.out.println("  Proxied scan: " + ip);
            }
            
            return result.toString();
        }
    }
}
