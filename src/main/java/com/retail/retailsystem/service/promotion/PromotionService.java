package com.retail.retailsystem.service.promotion;

import java.math.BigDecimal;

public interface PromotionService {
    BigDecimal calculatePrice(BigDecimal originalPrice);
}