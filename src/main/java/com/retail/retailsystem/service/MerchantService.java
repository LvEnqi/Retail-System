package com.retail.retailsystem.service;

import com.retail.retailsystem.dao.MerchantMapper;
import com.retail.retailsystem.entity.Merchant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MerchantService {

    @Autowired
    private MerchantMapper merchantMapper;

    public List<Merchant> list() {
        return merchantMapper.list();
    }

    public int apply(Merchant merchant) {
        if (merchant.getName() == null || merchant.getIdCard() == null || merchant.getName().trim().isEmpty()) throw new IllegalArgumentException("参数不完整，商家名称和身份证号不能为空");
        merchant.setStatus("待审核");
        return merchantMapper.insert(merchant);
    }
}