package com.acme.cancel.logging;

public class CancellationLogger {
    public void logCancellation(String correlationId, String reasonCode) {
        System.out.println("cancellation_event correlationId=" + correlationId + " reasonCode=" + reasonCode);
    }
}
