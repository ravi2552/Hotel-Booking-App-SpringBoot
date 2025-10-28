package com.ravi.projects.AirBnbApp.strategy;

import com.ravi.projects.AirBnbApp.entity.Inventory;

import java.math.BigDecimal;

public interface PricingStrategy {

    BigDecimal calculatePrice(Inventory inventory);
}

