package com.enterprise.checkout.controller;

import com.enterprise.checkout.service.CheckoutService;

public class CheckoutController {
    private final CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    public int checkout(String orderId, int subtotalCents) {
        return checkoutService.checkout(orderId, subtotalCents);
    }
}
