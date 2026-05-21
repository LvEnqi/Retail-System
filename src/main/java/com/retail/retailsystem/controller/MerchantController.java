package com.retail.retailsystem.controller;

import com.retail.retailsystem.entity.Merchant;
import com.retail.retailsystem.service.MerchantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/merchant")
public class    MerchantController {

    @Autowired
    private MerchantService merchantService;

    // 获取所有商家列表
    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> result = new HashMap<>();
        List<Merchant> merchantList = merchantService.list();
        result.put("code", 200);
        result.put("data", merchantList);
        return result;
    }

    // 提交商家入驻申请
    @PostMapping("/apply")
    public Map<String, Object> apply(@RequestBody Merchant merchant) {
        Map<String, Object> result = new HashMap<>();
        merchantService.apply(merchant);
        result.put("code", 200);
        result.put("msg", "入驻申请提交成功，状态为待审核");
        return result;
    }
}