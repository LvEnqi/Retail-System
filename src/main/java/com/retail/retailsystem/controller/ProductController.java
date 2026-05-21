package com.retail.retailsystem.controller;

import com.retail.retailsystem.entity.Product;
import com.retail.retailsystem.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    // 1. 添加商品
    @PostMapping("/add")
    public Map<String, Object> addProduct(@RequestBody Product product) {
        productService.apply(product);
        Map<String, Object> result = new HashMap<>();
        result.put("msg", "商品添加成功");
        result.put("code", 200);
        return result;
    }

    // 2. 获取商品列表
    @GetMapping("/list")
    public Map<String, Object> listProduct() {
        List<Product> list = productService.list();
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", list);
        return result;
    }

    // 3. 删除商品
    @PostMapping("/del")
    public Map<String, Object> delProduct(@RequestBody Map<String, Integer> params) {
        Long id = Long.valueOf(params.get("id"));
        productService.delete(id);
        Map<String, Object> result = new HashMap<>();
        result.put("msg", "商品删除成功");
        result.put("code", 200);
        return result;
    }
}