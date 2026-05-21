package com.retail.retailsystem.service.order;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class OrderEventPublisher {

    @Autowired
    private List<OrderEventListener> listeners;

    public void publish(OrderEvent event) {
        if (listeners != null) {
            listeners.forEach(listener -> listener.onPaySuccess(event));
        }
    }
}