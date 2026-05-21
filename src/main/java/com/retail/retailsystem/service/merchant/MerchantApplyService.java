package com.retail.retailsystem.service.merchant;

public abstract class MerchantApplyService {

    public final String applyProcess() {
        checkInfo();
        audit();
        openShop();
        return "商家入驻完成";
    }

    protected abstract void checkInfo();
    protected abstract void audit();

    private void openShop() {
        System.out.println("店铺开通成功");
    }
}