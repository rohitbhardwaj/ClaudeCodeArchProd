package com.enterprise.logging;

public class AppLogger {
    public void log(String correlationId, String reasonCode) {
        System.out.println("event correlationId=" + correlationId + " reasonCode=" + reasonCode);
    }
}
