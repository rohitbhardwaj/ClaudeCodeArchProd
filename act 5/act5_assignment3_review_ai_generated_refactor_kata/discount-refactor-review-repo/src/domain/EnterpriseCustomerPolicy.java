package com.acme.discount.domain;

public class EnterpriseCustomerPolicy {
    public boolean isEnterpriseCustomer(String customerId) {
        return customerId != null && customerId.startsWith("ENT-CUST-");
    }
}
