package com.acme.coupon.tests;

import com.acme.coupon.controller.MobileCheckoutController;
import com.acme.coupon.domain.Coupon;
import com.acme.coupon.domain.CouponPolicy;
import com.acme.coupon.service.CheckoutService;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * This is the flow the original AI-generated patch left broken:
 * it only touched WebCheckoutController, so mobile kept accepting
 * expired coupons. Fixing CouponPolicy directly closes this gap too.
 */
public class MobileCheckoutTest {

    private final LocalDate today = LocalDate.of(2026, 7, 15);
    private final MobileCheckoutController controller =
            new MobileCheckoutController(new CheckoutService(new CouponPolicy()));

    @Test
    void rejectsExpiredCouponInMobileCheckout() {
        Coupon expired = new Coupon(true, today.minusDays(1), 5);
        assertFalse(controller.checkout(expired, today));
    }

    @Test
    void acceptsValidCouponInMobileCheckout() {
        Coupon valid = new Coupon(true, today.plusDays(1), 5);
        assertTrue(controller.checkout(valid, today));
    }
}
