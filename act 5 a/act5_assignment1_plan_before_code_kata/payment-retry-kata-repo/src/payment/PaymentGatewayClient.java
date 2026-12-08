package com.acme.payment.payment;

public class PaymentGatewayClient {
    public String charge(String orderId, int amountCents, String idempotencyKey) {
        return "PAYMENT_APPROVED";
    }
}
