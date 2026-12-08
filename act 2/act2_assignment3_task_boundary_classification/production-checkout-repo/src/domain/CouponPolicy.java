package com.acme.checkout.domain;

public class CouponPolicy {
    public boolean isEnterpriseOnly(String couponCode) {
        return couponCode != null && couponCode.startsWith("ENT-");
    }
}
