package com.auction.server.model;

import java.time.LocalDate;

public class BidTransaction extends BaseEntity{
    private  Bidder bidder;  // lượt trả giá này là của bidder nào?
    private double amount; // lượng tiền đặt giá
    private LocalDate timeStamp; // thời điểm đặt giá
    public BidTransaction(Bidder bidder,double amount){
        this.bidder= bidder;
        this.amount= amount;
        timeStamp= LocalDate.now();
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getTimeStamp() {
        return timeStamp;
    }

    public Bidder getBidder() {
        return bidder;
    }
}
