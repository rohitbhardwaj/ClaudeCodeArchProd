package com.acme.tax.controller;

import com.acme.tax.pricing.PricingService;

public class MobileCheckoutController {
    private final PricingService pricingService;

    public MobileCheckoutController(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    public int checkout(String region, int subtotalCents) {
        return pricingService.calculateTotal(region, subtotalCents);
    }
}
