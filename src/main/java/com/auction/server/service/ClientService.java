package com.auction.server.service; // Chỉnh lại package cho đúng bên Client

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class ClientService {
    private static final String SERVER_IP = "localhost";
    private static final int SERVER_PORT = 8080; // Đã khớp với Server của bạn

    private Socket socket;
    private DataInputStream in;
    private DataOutputStream out;

    public ClientService() {
        try {
            this.socket = new Socket(SERVER_IP, SERVER_PORT);
            this.in = new DataInputStream(socket.getInputStream());
            this.out = new DataOutputStream(socket.getOutputStream());
            System.out.println("✅ Đã kết nối tới Auction Server!");
        } catch (IOException e) {
            System.err.println("❌ Lỗi: Không thể kết nối tới Server.");
        }
    }

    /**
     * Cập nhật: Thêm tham số role vào hàm
     */
    public String register(String username, String password, String gmail, String role) {
        try {
            if (socket == null || socket.isClosed()) return "CONNECTION_ERROR";

            // Gửi đủ 5 phần để Server không báo lỗi REGISTER_FAIL_FORMAT
            String message = "REGISTER|" + username + "|" + password + "|" + gmail + "|" + role;

            out.writeUTF(message);
            out.flush();
            System.out.println("-> Đã gửi lệnh: " + message);

            return in.readUTF();
        } catch (IOException e) {
            e.printStackTrace();
            return "ERROR";
        }
    }

    public void closeConnection() {
        try {
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}