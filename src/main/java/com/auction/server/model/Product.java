package com.auction.server.model;

public class Product extends BaseEntity{
    private String name;
    private String description; // mô tả
    private double startPrice;

    public Product(String name, String description, double startPrice) {
        this.description = description;
        this.name = name;
        this.startPrice = startPrice;
    }
    public Product (){}

    public String getDescription() {
        return description;
    }

    public String getName() {
        return name;
    }

    public double getStartPrice() {
        return startPrice;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStartPrice(double startPrice) {
        this.startPrice = startPrice;
    }
}
