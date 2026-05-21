package com.retail.retailsystem.service.promotion;

import java.math.BigDecimal;

public class DiscountDecorator implements PromotionService {

    private final PromotionService promotionService;

    public DiscountDecorator(PromotionService promotionService) {
        this.promotionService = promotionService;
    }

    @Override
    public BigDecimal calculatePrice(BigDecimal originalPrice) {
        BigDecimal price = promotionService.calculatePrice(originalPrice);
        // 打 8 折
        return price.multiply(new BigDecimal("0.8"));
    }
}