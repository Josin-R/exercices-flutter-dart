/* commande executer pour cmd: 
1- g++ MulticastReceiver.cpp -o MulticastReceiver.exe -lws2_32 -std=c++11
2- MulticastReceiver.exe 224.1.2.3 8888 **/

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
        bool done = false;
        char buffer[1024];
        
        int port = atoi(argv[2]);
        
        // Créer la socket
        SOCKET sock = socket(AF_INET, SOCK_DGRAM, 0);
        if (sock == INVALID_SOCKET) {
            throw std::runtime_error("Cannot create socket");
        }
        
        // Option pour réutiliser l'adresse (IMPORTANT)
        int reuse = 1;
        if (setsockopt(sock, SOL_SOCKET, SO_REUSEADDR, (char*)&reuse, sizeof(reuse)) < 0) {
            throw std::runtime_error("Cannot set reuse address");
        }
        
        // Configurer l'adresse locale pour bind
        struct sockaddr_in local_addr;
        memset(&local_addr, 0, sizeof(local_addr));
        local_addr.sin_family = AF_INET;
        local_addr.sin_port = htons(port);
        local_addr.sin_addr.s_addr = INADDR_ANY;  // Important: INADDR_ANY pas l'adresse multicast
        
        // Lier la socket
        if (bind(sock, (struct sockaddr*)&local_addr, sizeof(local_addr)) < 0) {
            throw std::runtime_error("Cannot bind socket - port may be in use");
        }
        
        // Rejoindre le groupe multicast
        struct ip_mreq mreq;
        memset(&mreq, 0, sizeof(mreq));
        inet_pton(AF_INET, argv[1], &mreq.imr_multiaddr);
        mreq.imr_interface.s_addr = INADDR_ANY;
        
        if (setsockopt(sock, IPPROTO_IP, IP_ADD_MEMBERSHIP, (char*)&mreq, sizeof(mreq)) < 0) {
            throw std::runtime_error("Cannot join multicast group");
        }
        
        std::cout << "Joined multicast group " << argv[1] << " on port " << port << std::endl;
        std::cout << "Waiting for messages... (Ctrl+C to stop)" << std::endl;
        
        while (!done) {
            struct sockaddr_in sender_addr;
            int sender_len = sizeof(sender_addr);
            int bytes_received = recvfrom(sock, buffer, sizeof(buffer) - 1, 0, 
                                          (struct sockaddr*)&sender_addr, &sender_len);
            
            if (bytes_received > 0) {
                buffer[bytes_received] = '\0';
                char sender_ip[INET_ADDRSTRLEN];
                inet_ntop(AF_INET, &sender_addr.sin_addr, sender_ip, INET_ADDRSTRLEN);
                std::cout << "Received " << bytes_received << " bytes from " 
                          << sender_ip << ": " << buffer << std::endl;
            }
        }
        
        // Quitter le groupe
        setsockopt(sock, IPPROTO_IP, IP_DROP_MEMBERSHIP, (char*)&mreq, sizeof(mreq));
        closesocket(sock);
        
    } catch (const std::exception& e) {
        std::cerr << "Error: " << e.what() << std::endl;
    }
    
    WSACleanup();
    return 0;
}