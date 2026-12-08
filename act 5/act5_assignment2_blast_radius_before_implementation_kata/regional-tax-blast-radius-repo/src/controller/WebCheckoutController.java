package com.acme.tax.controller;

import com.acme.tax.pricing.PricingService;

public class WebCheckoutController {
    private final PricingService pricingService;

    public WebCheckoutController(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    public int checkout(String region, int subtotalCents) {
        return pricingService.calculateTotal(region, subtotalCents);
    }
}
