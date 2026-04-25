package com.auction.shared;

import java.io.Serializable;
import java.time.LocalDate;
public class RegisterRequestDTO implements Serializable {
    private String gmail;
    private String username;
    private String password;
    private String role;

    // Bổ sung thêm các trường chi tiết vào chính DTO này
    private String phone;
    private LocalDate dateOfBirth;

    public RegisterRequestDTO(String gmail,String password,String username,String phone,LocalDate dateOfBirth, String role) {
        this.gmail= gmail;
        this.dateOfBirth = dateOfBirth;
        this.password = password;
        this.phone = phone;
        this.role = role;
        this.username = username;
    }
    public RegisterRequestDTO (String username, String password){
        this.username=username;
        this.password= password;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public String getRole() {
        return role;
    }

    public String getUsername() {
        return username;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setGmail(String gmail) {
        this.gmail = gmail;
    }
}
