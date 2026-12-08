package com.enterprise.checkout.service;

public class PaymentService {
    public boolean charge(String orderId, int totalCents) {
        return orderId != null && totalCents > 0;
    }
}
