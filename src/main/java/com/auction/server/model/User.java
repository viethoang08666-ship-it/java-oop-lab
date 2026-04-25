package com.auction.server.model;
import java.time.LocalDate;
public abstract class User extends BaseEntity {
     private String username;
     private String password;
     private String phone;
     private LocalDate dateOfBirth;
     private String role;// "SELLER" hoặc "BIDDER"
     private String gmail;

    public User(String gmail,String password,String username,LocalDate dateOfBirth, String phone, String role) {
        this.dateOfBirth = dateOfBirth;
        this.password = password;
        this.phone = phone;
        this.role = role;
        this.username = username;
        this.gmail= gmail;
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

    public String getGmail() {
        return gmail;
    }

    public void setGmail(String gmail) {
        this.gmail = gmail;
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

    // Constructor, Getters, Setters
    }


