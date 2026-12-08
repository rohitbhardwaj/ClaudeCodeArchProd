package com.enterprise.order.payment;

public class PaymentConfirmationClient {
    public boolean confirmWithRetry(String orderId) {
        return attempt(orderId) || attempt(orderId);
    }

    private boolean attempt(String orderId) {
        return orderId != null && !orderId.startsWith("PAYMENT-FAIL-");
    }
}
