package com.acme.coupon.tests;

import com.acme.coupon.domain.Coupon;
import com.acme.coupon.domain.CouponPolicy;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * CouponPolicy is the shared source of truth used by every checkout flow.
 * These tests exist at the domain level so the rule is enforced once,
 * not re-implemented per entry point.
 */
public class CouponPolicyTest {

    private final CouponPolicy policy = new CouponPolicy();
    private final LocalDate today = LocalDate.of(2026, 7, 15);

    @Test
    void rejectsExpiredCoupon() {
        Coupon expired = new Coupon(true, today.minusDays(1), 5);
        assertFalse(policy.canApply(expired, today));
    }

    @Test
    void acceptsActiveUnexpiredCouponWithRemainingUses() {
        Coupon valid = new Coupon(true, today.plusDays(1), 5);
        assertTrue(policy.canApply(valid, today));
    }

    @Test
    void rejectsInactiveCoupon() {
        Coupon inactive = new Coupon(false, today.plusDays(1), 5);
        assertFalse(policy.canApply(inactive, today));
    }

    @Test
    void rejectsCouponWithNoRemainingUses() {
        Coupon exhausted = new Coupon(true, today.plusDays(1), 0);
        assertFalse(policy.canApply(exhausted, today));
    }

    @Test
    void rejectsNullCoupon() {
        assertFalse(policy.canApply(null, today));
    }
}
