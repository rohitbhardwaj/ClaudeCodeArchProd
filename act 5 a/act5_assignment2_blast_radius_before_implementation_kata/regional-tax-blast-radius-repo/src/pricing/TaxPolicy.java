package com.acme.tax.pricing;

public class TaxPolicy {
    public int taxCents(String region, int subtotalCents) {
        if ("NO_TAX_REGION".equals(region)) {
            return 0;
        }
        return subtotalCents / 10;
    }

    public boolean isExemptRegion(String region) {
        return "NO_TAX_REGION".equals(region);
    }
}
