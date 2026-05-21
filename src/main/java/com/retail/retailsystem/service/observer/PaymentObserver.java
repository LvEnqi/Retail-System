package com.retail.retailsystem.service.observer;

public interface PaymentObserver {
    void onPaySuccess(String orderId);
}