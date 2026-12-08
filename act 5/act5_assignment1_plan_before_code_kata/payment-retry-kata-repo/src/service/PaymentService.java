package com.acme.payment.service;

import com.acme.payment.payment.PaymentGatewayClient;
import com.acme.payment.payment.IdempotencyKeyProvider;

public class PaymentService {
    private final PaymentGatewayClient gatewayClient;
    private final IdempotencyKeyProvider idempotencyKeyProvider;

    public PaymentService(PaymentGatewayClient gatewayClient, IdempotencyKeyProvider idempotencyKeyProvider) {
        this.gatewayClient = gatewayClient;
        this.idempotencyKeyProvider = idempotencyKeyProvider;
    }

    public String charge(String orderId, int amountCents) {
        String idempotencyKey = idempotencyKeyProvider.keyFor(orderId);
        return gatewayClient.charge(orderId, amountCents, idempotencyKey);
    }
}
