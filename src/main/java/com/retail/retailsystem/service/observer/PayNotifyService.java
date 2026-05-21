package com.retail.retailsystem.service.observer;

import java.util.ArrayList;
import java.util.List;

public class PayNotifyService {
    private final List<PaymentObserver> observers = new ArrayList<>();

    public void addObserver(PaymentObserver observer) {
        observers.add(observer);
    }

    public void paySuccess(String orderId) {
        System.out.println("订单支付成功");
        for (PaymentObserver observer : observers) {
            observer.onPaySuccess(orderId);
        }
    }
}