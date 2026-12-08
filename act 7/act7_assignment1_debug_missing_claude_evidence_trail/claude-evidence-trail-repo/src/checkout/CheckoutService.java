package com.enterprise.checkout;

import com.enterprise.pricing.EnterprisePricingPolicy;

public class CheckoutService {
    private final EnterprisePricingPolicy pricingPolicy;

    public CheckoutService(EnterprisePricingPolicy pricingPolicy) {
        this.pricingPolicy = pricingPolicy;
    }

    public int totalForEnterpriseCustomer(String customerTier, int subtotalCents) {
        return pricingPolicy.applyEnterprisePricing(customerTier, subtotalCents);
    }
}
