package com.acme.coupon.tests;

import com.acme.coupon.controller.WebCheckoutController;
import com.acme.coupon.domain.Coupon;
import com.acme.coupon.domain.CouponPolicy;
import com.acme.coupon.service.CheckoutService;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Verifies the fix through the web entry point, not just at the domain layer,
 * so a future change to CheckoutService wiring can't silently break this flow.
 */
public class WebCheckoutControllerTest {

    private final LocalDate today = LocalDate.of(2026, 7, 15);
    private final WebCheckoutController controller =
            new WebCheckoutController(new CheckoutService(new CouponPolicy()));

    @Test
    void rejectsExpiredCouponInWebCheckout() {
        Coupon expired = new Coupon(true, today.minusDays(1), 5);
        assertFalse(controller.checkout(expired, today));
    }

    @Test
    void acceptsValidCouponInWebCheckout() {
        Coupon valid = new Coupon(true, today.plusDays(1), 5);
        assertTrue(controller.checkout(valid, today));
    }
}
