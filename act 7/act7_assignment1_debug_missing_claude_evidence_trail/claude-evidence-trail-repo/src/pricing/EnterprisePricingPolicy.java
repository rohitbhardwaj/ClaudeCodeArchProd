package com.enterprise.pricing;

public class EnterprisePricingPolicy {
    public int applyEnterprisePricing(String customerTier, int subtotalCents) {
        if ("ENTERPRISE".equals(customerTier)) {
            return subtotalCents - 1000;
        }
        return subtotalCents;
    }
}
