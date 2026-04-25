package com.auction.client.controller;
import javafx.event.ActionEvent;
// đại diện cho sự kiện click: bấm button-> ActionEvent-> hàm nhận event này để execute
// dùng để xác định sự kiện nào xảy ra và nguồn gây ra (nút được bấm)
import javafx.fxml.FXML;
//Annotation FXML:đánh dấu biến, method => kết nối các UI component (button, textField, Lable) w code in controller
import javafx.fxml.FXMLLoader;
//load các tệp có định dạng FXML: kết nối giao diện FXML với mã Java
import javafx.scene.Node;
//lớp cha của tất cả các đối tượng có thể hiển thị trong một cảnh (Button, Label, TextField, ImageView,..)
import javafx.scene.Parent;
//lớp cơ sở cho tất cả các nút (nodes)/sử dụng làm gốc/ quản lý layout như VBox, HBox, StackPane, AnchorPane,...
import javafx.scene.Scene;
// scene giống parent nhưng mà rộng hơn: đại diện cho nội dung vật lý hiển thị bên trong một cửa sổ
import javafx.stage.Stage;
// đại diện cho cửa sổ chính (window) của ứng dụng; containaer cao cấp nhất
//Stage -> Scene -> Parent
import java.io.IOException;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class Login {
    // Các biến @FXML này được liên kết trực tiếp với các thành phần giao diện (TextField, PasswordField) bên file LoginView.fxml
    // Tên biến phải khớp chính xác với thuộc tính fx:id đã đặt bên file FXML
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    // @FXML đánh dấu đây là gọi từ file FXML
    public void handleCreateAccount(ActionEvent event){
        //truyền vào một ActionEvent
        try {
            // BƯỚC 1: Nạp bản thiết kế của màn hình Đăng ký (signUp.fxml) [cite: 6]
            Parent registerView = FXMLLoader.load(getClass().getResource("/com/auction/client/view/signUp.fxml"));
            // get source: tìm file trong resource
            //FXMLLoader.load: nạp vào và đọc file fxml


            // BƯỚC 2: Tạo một "Cảnh" mới cho màn hình Đăng ký
            Scene registerScene = new Scene(registerView);
            // đặt UI vào một cảnh
            //tại sao phải tạo một cảnh mới?

            // BƯỚC 3: Tìm xem cái "Sân khấu" (Stage) hiện tại đang ở đâu?
            // event.getSource() là cái vừa bấm, truyền vào trong handleCreateAccount
            // Từ cái nút đó, lấy tham chiếu đến cửa sổ đang chứa thành phần đang bị bấm
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            //cần thiết để thao tác trực tiếp trên cửa sổ như thay đổi Scene (chuyển màn hình), đóng ứng dụng
            // hoặc thay đổi kích thước/tiêu
            //vì trả về obj nên phải ép về node để có get scene
            //getSource là cái event => gọi từ nhỏ nhất lên to nhất vì cấu trúc lồng nhau của JavaFx


            // BƯỚC 4: Thay thế "Cảnh" cũ bằng "Cảnh" mới trên cùng 1 "Sân khấu"
            window.setScene(registerScene);
            //setScene là thay màn hình
            window.show();
            //Show(): hiện thị
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Hàm này được gọi khi người dùng nhấn nút "Continue" (Đăng nhập) trên giao diện
    // Nó được liên kết qua thuộc tính onAction="#handleLogin" của nút bấm trong file FXML
    @FXML
    public void handleLogin(ActionEvent event) {
        // Lấy dữ liệu người dùng đã nhập từ giao diện
        String username = usernameField.getText();
        String password = passwordField.getText();

        // Kiểm tra xem người dùng có bỏ trống trường nào không
        // Hàm trim() giúp loại bỏ khoảng trắng thừa ở đầu và cuối chuỗi
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            showAlert(AlertType.ERROR, "Lỗi đăng nhập", "Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu!");
            return; // Dừng hàm tại đây, không xử lý tiếp
        }

        // Logic đăng nhập tạm thời (MOCK DATA) để kiểm thử giao diện
        // TODO: Sau này sẽ gọi tới Server/Database để kiểm tra tài khoản thật ở đây
        if ("admin".equals(username) && "123456".equals(password)) {
            showAlert(AlertType.INFORMATION, "Đăng nhập thành công", "Chào mừng " + username + "!");
            // TODO: Viết code chuyển sang màn hình chính (Dashboard) sau khi đăng nhập thành công
        } else {
            showAlert(AlertType.ERROR, "Lỗi đăng nhập", "Tên đăng nhập hoặc mật khẩu không chính xác!");
        }
    }

    // Hàm tiện ích (Utility method) dùng để hiển thị hộp thoại thông báo (Alert) cho người dùng
    // Tái sử dụng để hiển thị thông báo lỗi hoặc thông báo thành công
    private void showAlert(AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);         // Đặt tiêu đề cho hộp thoại
        alert.setHeaderText(null);     // Không dùng Header (để null cho đẹp)
        alert.setContentText(message); // Đặt nội dung thông báo
        alert.showAndWait();           // Hiển thị hộp thoại và chờ người dùng bấm OK mới chạy tiếp code
    }
}