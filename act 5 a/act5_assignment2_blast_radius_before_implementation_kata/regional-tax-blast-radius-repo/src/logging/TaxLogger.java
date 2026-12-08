package com.acme.tax.logging;

public class TaxLogger {
    public void logDecision(String correlationId, String reasonCode, String region) {
        System.out.println("tax_event correlationId=" + correlationId + " reasonCode=" + reasonCode + " region=" + region);
    }
}
