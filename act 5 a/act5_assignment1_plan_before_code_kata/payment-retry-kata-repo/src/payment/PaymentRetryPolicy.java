package com.acme.payment.payment;

public class PaymentRetryPolicy {
    public boolean shouldRetry(String gatewayResult, int attemptNumber) {
        // Existing conservative behavior: no retry until explicitly approved.
        return false;
    }

    public int maxAttempts() {
        return 1;
    }
}
