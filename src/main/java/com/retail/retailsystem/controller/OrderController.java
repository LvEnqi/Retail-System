package com.retail.retailsystem.controller;

import com.retail.retailsystem.entity.Order;
import com.retail.retailsystem.service.order.OrderService; // 修正：导入正确包路径
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // 获取所有订单列表
    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> result = new HashMap<>();
        List<Order> orderList = orderService.list();
        result.put("code", 200);
        result.put("data", orderList);
        return result;
    }

    // 创建订单（和前端页面的表单提交对接）
    @PostMapping("/create")
    public Map<String, Object> create(@RequestBody Order order) {
        Map<String, Object> result = new HashMap<>();
        orderService.create(order);
        result.put("code", 200);
        result.put("msg", "订单创建成功");
        return result;
    }

    // 支付订单（修正：去掉重复的/api/order）
    @PostMapping("/pay")
    public Map<String, Object> pay(@RequestBody Map<String, String> params) {
        String orderId = params.get("orderId");
        orderService.payOrder(orderId);

        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("msg", "支付成功");
        return result;
    }
}