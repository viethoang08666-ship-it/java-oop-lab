package com.auction.client;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // ĐƯỜNG DẪN: Đây là chỗ hay sai nhất!
        // Nó phải trỏ đúng từ thư mục resources vào file FXML của em.
        // Dựa trên ảnh của em: /com/auction/client/view/LoginView.fxml
        Parent root = FXMLLoader.load(getClass().getResource("/com/auction/client/view/LoginView.fxml"));

        // Thiết lập tiêu đề cửa sổ
        primaryStage.setTitle("Ứng dụng đấu giá - Đăng nhập");

        // Gắn Scene (Cảnh) vào Stage (Sân khấu)
        primaryStage.setScene(new Scene(root));

        // Hiện cửa sổ lên
        primaryStage.show();
    }

    public static void main(String[] args) {
        // Lệnh này để kích hoạt JavaFX
        launch(args);
    }
}