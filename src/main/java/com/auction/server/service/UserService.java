package com.auction.server.service;

import com.auction.server.dao.UserDAOImpl;
import com.auction.server.model.User;

public class UserService {
    private UserDAOImpl userDAO;

    public UserService() {
        this.userDAO = new UserDAOImpl();
    }

    // Nghiệp vụ đăng ký
    public boolean registerUser(User user) {
        // Có thể thêm logic kiểm tra username đã tồn tại chưa ở đây
        return userDAO.addUser(user);
    }

    // Nghiệp vụ đăng nhập
    public User login(String username, String password) {
        User user = userDAO.getUserByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user; // Đăng nhập thành công
        }
        return null; // Sai tài khoản hoặc mật khẩu
    }
}