package com.acme.cancel.domain;

public class RefundPolicy {
    public int refundForCancellation(String reason, int paidCents, boolean lateCancellation) {
        // Existing behavior: cancellation reason does not change refund amount here.
        return paidCents;
    }
}
