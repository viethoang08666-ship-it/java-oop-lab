package com.auction.server.model;
import java.util.UUID;
public abstract class BaseEntity {
    private String id;
    public BaseEntity (){
        this.id= UUID.randomUUID().toString();
    }
    }

