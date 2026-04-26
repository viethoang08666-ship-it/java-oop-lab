package com.auction.server.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static Connection connection;

    // Đổi mật khẩu "123456" thành mật khẩu MySQL trên máy của bạn
    private static final String URL = "jdbc:mysql://localhost:3306/auction_system_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Phvviet4507@";

    // Hàm lấy kết nối (Singleton)
    public static Connection getConnection() {
        if (connection == null) {
            try {
                // Tải driver MySQL
                Class.forName("com.mysql.cj.jdbc.Driver");
                // Tạo kết nối
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Kết nối MySQL thành công!");
            } catch (ClassNotFoundException | SQLException e) {
                e.printStackTrace();
                System.out.println("Kết nối MySQL thất bại!");
            }
        }
        return connection;
    }
}