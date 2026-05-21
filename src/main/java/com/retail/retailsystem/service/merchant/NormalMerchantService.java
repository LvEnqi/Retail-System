package com.retail.retailsystem.service.merchant;

public class NormalMerchantService extends MerchantApplyService {
    @Override
    protected void checkInfo() {
        System.out.println("校验普通商家信息");
    }

    @Override
    protected void audit() {
        System.out.println("普通商家审核");
    }
}