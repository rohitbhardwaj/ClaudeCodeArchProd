package com.enterprise.checkout.service;

public class CheckoutService {
    private final PricingService pricingService;
    private final PaymentService paymentService;

    public CheckoutService(PricingService pricingService, PaymentService paymentService) {
        this.pricingService = pricingService;
        this.paymentService = paymentService;
    }

    public int checkout(String orderId, int subtotalCents) {
        int total = pricingService.price(subtotalCents);
        paymentService.charge(orderId, total);
        return total;
    }
}
