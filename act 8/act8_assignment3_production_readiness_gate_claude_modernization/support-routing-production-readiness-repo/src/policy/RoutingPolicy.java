package com.enterprise.support.policy;

public class RoutingPolicy {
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
