package com.enterprise.order.logging;

public class OrderLogger {
    public void logRejected(String reasonCode) {
        System.out.println("order_rejected reasonCode=" + reasonCode);
    }

    public void logAccepted(String reasonCode) {
        System.out.println("order_accepted reasonCode=" + reasonCode);
    }
}
