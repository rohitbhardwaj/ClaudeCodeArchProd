package com.acme.tax.refund;

import com.acme.tax.pricing.TaxPolicy;

public class RefundService {
    private final TaxPolicy taxPolicy;

    public RefundService(TaxPolicy taxPolicy) {
        this.taxPolicy = taxPolicy;
    }

    public int refundTotal(String region, int subtotalCents) {
        return subtotalCents + taxPolicy.taxCents(region, subtotalCents);
    }
}
