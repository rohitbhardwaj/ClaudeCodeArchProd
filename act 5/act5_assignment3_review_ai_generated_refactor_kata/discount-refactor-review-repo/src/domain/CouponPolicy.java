package com.acme.discount.domain;

import java.time.LocalDate;

public class CouponPolicy {
    public boolean isExpired(LocalDate expirationDate, LocalDate today) {
        if (expirationDate == null || today == null) {
            return true;
        }
        return expirationDate.isBefore(today);
    }

    public boolean isEnterpriseOnly(String couponCode) {
        return couponCode != null && couponCode.startsWith("ENT-");
    }

    public boolean isKnownCoupon(String couponCode) {
        return couponCode != null && !couponCode.isBlank();
    }
}
