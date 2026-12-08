package com.acme.payment.payment;

public class IdempotencyKeyProvider {
    public String keyFor(String orderId) {
        return "idem-" + orderId;
    }
}
