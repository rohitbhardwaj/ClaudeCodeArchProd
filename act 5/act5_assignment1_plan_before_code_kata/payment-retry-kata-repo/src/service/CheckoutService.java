package com.acme.payment.service;

public class CheckoutService {
    private final PaymentService paymentService;

    public CheckoutService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public String checkout(String orderId, int amountCents, String channel) {
        return paymentService.charge(orderId, amountCents);
    }
}
