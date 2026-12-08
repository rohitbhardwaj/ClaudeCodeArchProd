package com.acme.tax.invoice;

import com.acme.tax.pricing.PricingService;

public class InvoiceService {
    private final PricingService pricingService;

    public InvoiceService(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    public int generateInvoiceTotal(String region, int subtotalCents) {
        return pricingService.calculateTotal(region, subtotalCents);
    }
}
