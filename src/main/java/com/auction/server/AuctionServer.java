package com.auction.server;

import com.auction.server.handler.ClientHandler;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class AuctionServer {
    // Định nghĩa cổng kết nối cho Server
    private static final int PORT = 8080;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("=========================================");
            System.out.println("🔥 AUCTION SERVER ĐANG CHẠY TẠI PORT " + PORT + " 🔥");
            System.out.println("=========================================");

            // Vòng lặp vô hạn để đón nhận nhiều Client
            while (true) {
                // Server bị block ở đây chờ Client kết nối tới
                Socket clientSocket = serverSocket.accept();
                System.out.println("✅ Có Client mới vừa kết nối từ IP: " + clientSocket.getInetAddress());

                // Ném Client này cho một Handler xử lý trên một luồng (Thread) riêng biệt
                ClientHandler handler = new ClientHandler(clientSocket);
                handler.start();
            }

        } catch (IOException e) {
            System.err.println("Lỗi khi khởi động Server: " + e.getMessage());
            e.printStackTrace();
        }
    }
}