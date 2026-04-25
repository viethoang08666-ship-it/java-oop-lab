package com.auction.client.controller;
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
    @FXML private PasswordField passwordField; // Dùng PasswordField để mật khẩu bị ẩn đi khi gõ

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
        // 1. Thu thập dữ liệu từ tất cả các ô nhập trên giao diện
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();

        // 2. Validate (Kiểm tra) dữ liệu đầu vào cơ bản: Không được để trống
        // Hàm trim() xóa dấu cách thừa hai đầu
        if (firstName == null || firstName.trim().isEmpty() ||
            lastName == null || lastName.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {
            
            // Nếu phát hiện có ô bị trống, báo lỗi và dừng chạy tiếp (return)
            showAlert(AlertType.ERROR, "Lỗi đăng ký", "Vui lòng nhập đầy đủ thông tin bắt buộc (Tên, Họ, Email, Mật khẩu)!");
            return;
        }

        // 3. Kiểm tra định dạng email bằng Biểu thức chính quy (Regex)
        // Dấu hiệu nhận biết: Phải có ký tự, chữ số, có chữ @ và tên miền phía sau
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            showAlert(AlertType.ERROR, "Lỗi định dạng", "Email không hợp lệ!");
            return;
        }

        // 4. Kiểm tra độ dài mật khẩu để đảm bảo bảo mật cơ bản (ví dụ: tối thiểu 6 ký tự)
        if (password.length() < 6) {
            showAlert(AlertType.ERROR, "Lỗi mật khẩu", "Mật khẩu phải có ít nhất 6 ký tự!");
            return;
        }

        // 5. Nếu mọi thứ hợp lệ (qua hết các bước kiểm tra trên)
        // Hiện thông báo thành công. (MOCK LOGIC)
        showAlert(AlertType.INFORMATION, "Thành công", "Đăng ký thành công tài khoản: " + email);
        
        // TODO: Đoạn này sau này sẽ gọi Server để insert thông tin vào Database thay vì chỉ thông báo suông
        // TODO: Có thể chuyển người dùng về trang đăng nhập (loginView) hoặc tự động đăng nhập sau khi tạo tài khoản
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
