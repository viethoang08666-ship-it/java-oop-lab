package com.auction.server.handler;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class ClientHandler extends Thread {
    private Socket clientSocket;
    private DataInputStream in;
    private DataOutputStream out;

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        try {
            // Khởi tạo luồng vào/ra để giao tiếp với Client
            in = new DataInputStream(clientSocket.getInputStream());
            out = new DataOutputStream(clientSocket.getOutputStream());

            String clientMessage;
            // Liên tục lắng nghe yêu cầu từ Client
            while (true) {
                clientMessage = in.readUTF();
                System.out.println("Nhận được từ Client: " + clientMessage);

                // TODO: Xử lý chuỗi yêu cầu (VD: "LOGIN|admin|123456") và gọi UserService tương ứng

                // Phản hồi lại Client
                out.writeUTF("Server đã xử lý yêu cầu: " + clientMessage);
            }

        } catch (IOException e) {
            System.out.println("Client đã ngắt kết nối: " + clientSocket.getInetAddress());
        } finally {
            try {
                if (in != null) in.close();
                if (out != null) out.close();
                if (clientSocket != null) clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}