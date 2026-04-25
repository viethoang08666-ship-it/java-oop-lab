package com.auction.server.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Bidder extends User {
    private List<BidTransaction> bidTransactionsList= new ArrayList<>();
    public Bidder(String gmail,String password,String username,LocalDate dateOfBirth, String phone, String role) {
        super(gmail,password,username,dateOfBirth, phone,role);
    }
    public void addBidTransaction(BidTransaction bidTransaction){
        this.bidTransactionsList.add(bidTransaction);
    }


}
