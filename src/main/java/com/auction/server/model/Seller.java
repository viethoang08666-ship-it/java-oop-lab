package com.auction.server.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Seller extends User{
    private List<Product> product= new ArrayList<>();
    private double shopRating;   // điểm uy tín của shop
    public Seller(String gmail,String password,String username,LocalDate dateOfBirth, String phone, String role) {
        super(gmail,password,username,dateOfBirth, phone,role);
    }
    public void addShopRating(double points){
        shopRating+= points;
        // thêm điểm đánh giá
    }

    public double getShopRating() {
        return shopRating;
    }
    public void addProduct(Product product){
        this.product.add(product);
        // thêm sản phẩm vào danh sách hàng mình bán
    }
}
