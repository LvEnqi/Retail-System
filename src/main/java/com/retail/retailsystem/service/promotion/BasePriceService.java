package com.retail.retailsystem.service.promotion;

import java.math.BigDecimal;

public class BasePriceService implements PromotionService {
    @Override
    public BigDecimal calculatePrice(BigDecimal originalPrice) {
        return originalPrice;
    }
}