package com.enterprise.support.routing;

public class LegacySupportRouter {
    public String route(String reasonCode, boolean enterpriseCustomer) {
        if ("BILLING_ISSUE".equals(reasonCode)) {
            return enterpriseCustomer ? "ENTERPRISE_BILLING" : "BILLING";
        }
        if ("TECHNICAL_ISSUE".equals(reasonCode)) {
            return "TECH_SUPPORT";
        }
        return "GENERAL_SUPPORT";
    }
}
