package com.acme.coupon.tests;

import com.acme.coupon.batch.InvoiceCheckoutJob;
import com.acme.coupon.domain.Coupon;
import com.acme.coupon.domain.CouponPolicy;
import com.acme.coupon.service.CheckoutService;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Same gap as mobile: the batch invoice flow shares CheckoutService/CouponPolicy,
 * so it was silently accepting expired coupons until the domain fix.
 */
public class InvoiceCheckoutJobTest {

    private final LocalDate today = LocalDate.of(2026, 7, 15);
    private final InvoiceCheckoutJob job =
            new InvoiceCheckoutJob(new CheckoutService(new CouponPolicy()));

    @Test
    void rejectsExpiredCouponInBatchInvoiceCheckout() {
        Coupon expired = new Coupon(true, today.minusDays(1), 5);
        assertFalse(job.processInvoiceWithCoupon(expired, today));
    }

    @Test
    void acceptsValidCouponInBatchInvoiceCheckout() {
        Coupon valid = new Coupon(true, today.plusDays(1), 5);
        assertTrue(job.processInvoiceWithCoupon(valid, today));
    }
}
