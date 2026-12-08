package com.acme.coupon.domain;

import java.time.LocalDate;

public class CouponPolicy {

    public boolean canApply(Coupon coupon, LocalDate today) {
        if (coupon == null) {
            return false;
        }

        if (coupon.getExpiresOn().isBefore(today)) {
            return false;
        }

        return coupon.isActive() && coupon.getRemainingUses() > 0;
    }
}
