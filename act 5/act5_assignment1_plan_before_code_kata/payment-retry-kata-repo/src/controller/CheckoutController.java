package com.acme.payment.controller;

import com.acme.payment.service.CheckoutService;

public class CheckoutController {
    private final CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    public String checkout(String orderId, int amountCents) {
        return checkoutService.checkout(orderId, amountCents, "WEB");
    }
}
