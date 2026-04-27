package com.auction.server.handler;

import com.auction.server.model.User;
import com.auction.server.service.UserService;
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
            // 1. Khởi tạo luồng vào/ra để giao tiếp với Client
            in = new DataInputStream(clientSocket.getInputStream());
            out = new DataOutputStream(clientSocket.getOutputStream());

            // 2. Gọi UserService để chuẩn bị làm việc với Database
            UserService userService = new UserService();

            String clientMessage;

            // 3. Liên tục lắng nghe yêu cầu từ Client
            while (true) {
                // Đọc chuỗi tin nhắn Client gửi tới
                clientMessage = in.readUTF();
                System.out.println("Nhận được từ Client: " + clientMessage);

                // 4. Bóc tách chuỗi dựa vào ký tự |
                // Ví dụ Client gửi: REGISTER|nguyenvana@gmail.com|123456|Nguyễn Văn|A
                String[] parts = clientMessage.split("\\|");
                String command = parts[0]; // Chữ đầu tiên luôn là Tên Lệnh (REGISTER, LOGIN...)

                // 5. Xử lý theo từng lệnh
                switch (command) {
                    case "REGISTER":
                        // Kiểm tra xem Client có gửi đủ 5 phần không (Lệnh, email, pass, họ, tên)
                        if (parts.length >= 5) {
                            User newUser = new User();
                            newUser.setUsername(parts[1]); // Dùng tạm email làm tên đăng nhập
                            newUser.setGmail(parts[1]);    // Lưu luôn vào cột gmail
                            newUser.setPassword(parts[2]); // Mật khẩu
                            newUser.setRole("BIDDER");     // Mặc định tài khoản mới là Người đấu giá

                            // Ném dữ liệu xuống Database thông qua UserService
                            boolean isSuccess = userService.registerUser(newUser);

                            // Phản hồi lại cho Client biết kết quả
                            if (isSuccess) {
                                out.writeUTF("REGISTER_SUCCESS");
                                System.out.println("-> Đã lưu User mới vào Database thành công!");
                            } else {
                                out.writeUTF("REGISTER_FAIL");
                                System.out.println("-> Lưu thất bại (Có thể do trùng Email/Username).");
                            }
                        } else {
                            out.writeUTF("REGISTER_FAIL_FORMAT"); // Báo lỗi nếu Client gửi thiếu dữ liệu
                        }
                        break;

                    case "LOGIN":
                        // TODO: Phần Đăng nhập chúng ta sẽ viết sau
                        out.writeUTF("LOGIN_FAIL");
                        break;

                    default:
                        out.writeUTF("UNKNOWN_COMMAND");
                        System.out.println("Lỗi: Không hiểu lệnh từ Client!");
                }
            }

        } catch (IOException e) {
            System.out.println("Client đã ngắt kết nối: " + clientSocket.getInetAddress());
        } finally {
            // Dọn dẹp, đóng kết nối khi Client thoát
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