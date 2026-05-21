package com.retail.retailsystem.service.order;

public interface OrderEventListener {
    void onPaySuccess(OrderEvent event);
}