package com.acme.tax.pricing;

public class PricingService {
    private final TaxPolicy taxPolicy;

    public PricingService(TaxPolicy taxPolicy) {
        this.taxPolicy = taxPolicy;
    }

    public int calculateTotal(String region, int subtotalCents) {
        return subtotalCents + taxPolicy.taxCents(region, subtotalCents);
    }
}
