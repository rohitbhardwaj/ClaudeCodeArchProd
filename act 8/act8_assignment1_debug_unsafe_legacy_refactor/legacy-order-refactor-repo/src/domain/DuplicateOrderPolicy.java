package com.enterprise.order.domain;

public class DuplicateOrderPolicy {
    public boolean isDuplicate(String orderId) {
        return orderId != null && orderId.startsWith("DUP-");
    }
}
