package com.auction.server.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Auction extends BaseEntity{
    private Product product;
    private Seller seller;
    private BidTransaction currentHighestBid;
    private LocalDate startTime;
    private LocalDate endTime;
    private String auctionStatus;  //UPCOMING , ONGOING,ENDED
    private List<BidTransaction> bidHistory= new ArrayList<>();

    public Auction( Seller seller,Product product,String auctionStatus,  LocalDate startTime, LocalDate endTime,BidTransaction currentHighestBid) {
        this.auctionStatus = auctionStatus;
        this.currentHighestBid = currentHighestBid;
        this.endTime = endTime;
        this.product = product;
        this.seller = seller;
        this.startTime = startTime;
    }
    public synchronized boolean placeBid(BidTransaction bid){ // tránh việc xung đột lôgic
        LocalDate now= LocalDate.now();
        if (now.isBefore(startTime)|| now.isAfter(endTime)){
            return false;
            // đặt giá khi phiên chưa bắt đầu
        }
        if(bid.getAmount()<currentHighestBid.getAmount() && currentHighestBid !=null){
            return false;
            // giá thấp hơn giá cao nhất hiện tại
        }
        currentHighestBid= bid;
        bidHistory.add(bid);
        return true;
    }

    public Bidder getCurrentWinner() {
        if(currentHighestBid!=null){
            return currentHighestBid.getBidder();
            // trả về bidder đang chiên thắng hiện tại
        }
        return null;
    }
    public double getHighestPrice(){
        if(currentHighestBid!=null){
            return currentHighestBid.getAmount();
            // trả bề giá cao nhất hiện tại
        }
        return product.getStartPrice();
        // trả về giá gốc/ gi khởi điểm của sản phẩm

    }

}
