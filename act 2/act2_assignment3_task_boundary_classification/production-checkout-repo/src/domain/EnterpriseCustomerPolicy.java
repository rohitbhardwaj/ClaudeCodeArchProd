package com.acme.checkout.domain;

public class EnterpriseCustomerPolicy {
    public boolean isEnterpriseCustomer(String customerId) {
        return customerId != null && customerId.startsWith("ENT-CUST-");
    }
}
