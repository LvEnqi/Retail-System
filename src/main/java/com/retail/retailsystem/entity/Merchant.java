package com.retail.retailsystem.entity;

import lombok.Data;

@Data
public class Merchant {
    private Long id;
    private String name;
    private String phone;
    private String status;
    private String idCard;
    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }
}

