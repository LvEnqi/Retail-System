package com.retail.retailsystem.service.order;

import org.springframework.stereotype.Component;

@Component
public class SalesUpdateListener implements OrderEventListener {
    @Override
    public void onPaySuccess(OrderEvent event) {
        System.out.println("[观察者模式] 订单支付成功，更新销量：" + event.getOrderId());
    }
}