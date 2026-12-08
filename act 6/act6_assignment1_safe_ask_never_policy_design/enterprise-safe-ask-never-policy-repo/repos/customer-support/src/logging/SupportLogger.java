package com.enterprise.support.logging;

public class SupportLogger {
    public void log(String correlationId, String reasonCode) {
        System.out.println("support_event correlationId=" + correlationId + " reasonCode=" + reasonCode);
    }
}
