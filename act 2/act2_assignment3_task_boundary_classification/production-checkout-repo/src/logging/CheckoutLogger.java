package com.acme.checkout.logging;

public class CheckoutLogger {
    public void log(String correlationId, String reasonCode) {
        System.out.println("checkout correlationId=" + correlationId + " reasonCode=" + reasonCode);
    }
}
