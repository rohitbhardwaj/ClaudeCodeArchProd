package com.enterprise.support.logging;

public class SupportLogger {
    public void logTicketEvent(String correlationId, String reasonCode) {
        System.out.println("support_event correlationId=" + correlationId + " reasonCode=" + reasonCode);
    }

    /*
     * Incident version added:
     * customerEmail
     *
     * Correct version must not log customerEmail.
     */
}
