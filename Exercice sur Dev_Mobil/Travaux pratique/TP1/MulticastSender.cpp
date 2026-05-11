/* commande executer pour cmd: 
1- g++ MulticastSender.cpp -o MulticastSender.exe -lws2_32 -std=c++11
2- MulticastSender.exe 224.1.2.3 8888
**/

#include <iostream>
#include <string>
#include <cstring>
#include <winsock2.h>
#include <ws2tcpip.h>

#pragma comment(lib, "ws2_32.lib")

int main(int argc, char* argv[]) {
    if (argc != 3) {
        std::cerr << "Usage: " << argv[0] << " <multicast_address> <port>" << std::endl;
        return 1;
    }

    WSADATA wsaData;
    if (WSAStartup(MAKEWORD(2, 2), &wsaData) != 0) {
        std::cerr << "WSAStartup failed" << std::endl;
        return 1;
    }

    try {
        std::string sendString;
        
        // Créer la socket
        SOCKET sock = socket(AF_INET, SOCK_DGRAM, 0);
        if (sock == INVALID_SOCKET) {
            throw std::runtime_error("Cannot create socket");
        }
        
        // Configurer l'adresse de destination
        struct sockaddr_in dest_addr;
        dest_addr.sin_family = AF_INET;
        dest_addr.sin_port = htons(atoi(argv[2]));
        inet_pton(AF_INET, argv[1], &dest_addr.sin_addr);
        
        // Option TTL (Time To Live)
        int ttl = 1;
        if (setsockopt(sock, IPPROTO_IP, IP_MULTICAST_TTL, (char*)&ttl, sizeof(ttl)) < 0) {
            throw std::runtime_error("Cannot set TTL");
        }
        
        std::cout << "Begin typing (return to send, Ctrl-C to quit):" << std::endl;
        
        while (std::getline(std::cin, sendString)) {
            if (sendString.empty()) continue;
            
            int bytes_sent = sendto(sock, sendString.c_str(), sendString.length(), 0,
                                    (struct sockaddr*)&dest_addr, sizeof(dest_addr));
            
            if (bytes_sent < 0) {
                std::cerr << "Error sending packet" << std::endl;
            }
        }
        
        closesocket(sock);
        
    } catch (const std::exception& e) {
        std::cerr << e.what() << std::endl;
    }
    
    WSACleanup();
    return 0;
}