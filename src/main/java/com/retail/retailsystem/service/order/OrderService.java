package com.retail.retailsystem.service.order;

import com.retail.retailsystem.dao.OrderMapper;
import com.retail.retailsystem.entity.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private OrderEventPublisher eventPublisher;

    public List<Order> list() {
        return orderMapper.list();
    }

    public int create(Order order) {
        order.setOrderId("ORDER_" + System.currentTimeMillis());
        order.setOrderState("待支付");
        return orderMapper.insertOrder(order);
    }

    public void payOrder(String orderId) {
        orderMapper.updateState(orderId, "已支付");
        eventPublisher.publish(new OrderEvent(orderId));
    }
}