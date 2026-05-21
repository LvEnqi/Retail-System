package com.retail.retailsystem.service.observer;

public class SmsNotifyService implements PaymentObserver {
    @Override
    public void onPaySuccess(String orderId) {
        System.out.println("短信通知：订单" + orderId + "支付成功");
    }
}