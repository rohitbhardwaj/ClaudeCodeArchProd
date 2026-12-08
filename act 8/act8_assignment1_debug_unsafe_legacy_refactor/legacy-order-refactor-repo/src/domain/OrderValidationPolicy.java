package com.enterprise.order.domain;

public class OrderValidationPolicy {
    public boolean isValidAmount(int amountCents) {
        return amountCents > 0 && amountCents <= 500000;
    }
}
