package com.auction.server.dao;

import com.auction.server.model.User; // Cần import Model tương ứng

public interface Userdao {
    // Phương thức thêm người dùng mới (Đăng ký)
    boolean addUser(User user);

    // Phương thức lấy thông tin người dùng theo username (Đăng nhập)
    User getUserByUsername(String username);
}