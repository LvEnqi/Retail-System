package com.retail.retailsystem.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class Order {
    private String orderId;
    private String orderType;
    private String orderState;
    private BigDecimal amount;
    private Date createTime;
}