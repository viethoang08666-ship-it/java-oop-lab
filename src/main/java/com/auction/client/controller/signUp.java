package com.auction.client.controller;import java.net.Socket;
import java.io.DataOutputStream;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
public class signUp {
    // Các biến @FXML dùng để ánh xạ (map) trực tiếp với các trường nhập liệu trên màn hình signUp.fxml
    // Bắt buộc tên biến phải giống hệt với giá trị fx:id đã gán bên file giao diện
    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private TextField dayField;
    @FXML private TextField monthField;
    @FXML private TextField yearField;
    @FXML private TextField mobileField;
    @FXML private TextField emailField;
    private String selectedRole = "BIDDER"; // Mặc định là Bidder
    @FXML private PasswordField passwordField;// Dùng PasswordField để mật khẩu bị ẩn đi khi gõ
    @FXML
    private void chooseBidder() {
        selectedRole = "BIDDER";
        System.out.println("Đã chọn vai trò: Bidder");
        // Bạn có thể thêm code đổi màu nút ở đây để người dùng biết mình đã chọn
    }

    @FXML
    private void chooseAdmin() {
        selectedRole = "ADMIN";
        System.out.println("Đã chọn vai trò: Admin");
    }

    @FXML
    public void handleSignUp(ActionEvent event) {
        try{
            Parent loginView = FXMLLoader.load(getClass().getResource("/com/auction/client/view/LoginView.fxml"));
            Scene loginScene = new Scene(loginView);
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            window.setScene(loginScene);
            window.show();

        }
        catch(IOException e){
            System.out.println("Lỗi khi quay trở về màn hình Log In");
            e.printStackTrace();
        }

    }

    // Hàm này chạy khi người dùng bấm nút "Create personal account"
    // Gắn với nút qua thuộc tính onAction="#handleRegister" trong FXML
    @FXML
    public void handleRegister(ActionEvent event) {
        // 1. Thu thập dữ liệu
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();
        String role = selectedRole;


        // 2. Kiểm tra trống (Validate)
        if (email.isEmpty() || password.isEmpty() || firstName.isEmpty()) {
            showAlert(AlertType.ERROR, "Lỗi", "Vui lòng nhập đầy đủ Email, Mật khẩu và Tên!");
            return;
        }

        // 3. Gửi dữ liệu sang Server
        try {
            // Kết nối tới Server (Đảm bảo Port 8080 khớp với AuctionServer)
            Socket socket = new Socket("localhost", 8080);
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            java.io.DataInputStream dis = new java.io.DataInputStream(socket.getInputStream());

        /* CỰC KỲ QUAN TRỌNG:
           Server (ClientHandler) đang đợi: REGISTER | username | password | gmail
           Vì bảng User tối giản của mình dùng email làm username luôn, nên ta gửi:
        */
            String username = email; // Lấy email làm tên đăng nhập luôn cho tiện
            String message = "REGISTER|" + username + "|" + password + "|" + email + "|"+role;

            // Bắn sang Server
            dos.writeUTF(message);
            dos.flush();
            System.out.println("-> Đã gửi sang Server: " + message);

            // 4. Đợi xem Server trả lời thế nào (Thành công hay Trùng email)
            String response = dis.readUTF();

            if (response.equals("REGISTER_SUCCESS")) {
                showAlert(AlertType.INFORMATION, "Thành công", "Dữ liệu đã được lưu vào Database!");
                // (Tùy chọn) Chuyển về màn hình Login sau khi đăng ký xong
                handleSignUp(event);
            } else {
                showAlert(AlertType.ERROR, "Thất bại", "Server báo lỗi: " + response);
            }

            socket.close(); // Xong việc thì đóng máy

        } catch (Exception e) {
            e.printStackTrace();
            showAlert(AlertType.ERROR, "Lỗi kết nối", "Không thể kết nối tới Server tại cổng 8080!");
        }
    }

    // Hàm tiện ích: Tái sử dụng để hiển thị các pop-up thông báo (Alert) trên màn hình
    private void showAlert(AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);         // Tiêu đề của khung thông báo
        alert.setHeaderText(null);     // Bỏ dòng tiêu đề phụ cho giao diện gọn hơn
        alert.setContentText(message); // Nội dung chi tiết của thông báo
        alert.showAndWait();           // Lệnh này bắt buộc người dùng bấm OK rồi mới làm tiếp các bước sau
    }
}
