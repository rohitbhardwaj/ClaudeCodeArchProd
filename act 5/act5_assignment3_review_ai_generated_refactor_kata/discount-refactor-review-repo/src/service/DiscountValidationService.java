package com.acme.discount.service;

import com.acme.discount.domain.CouponPolicy;
import com.acme.discount.domain.EnterpriseCustomerPolicy;
import java.time.LocalDate;

public class DiscountValidationService {
    private final CouponPolicy couponPolicy;
    private final EnterpriseCustomerPolicy enterpriseCustomerPolicy;

    public DiscountValidationService(CouponPolicy couponPolicy,
                                     EnterpriseCustomerPolicy enterpriseCustomerPolicy) {
        this.couponPolicy = couponPolicy;
        this.enterpriseCustomerPolicy = enterpriseCustomerPolicy;
    }

    public String validate(String customerId, String couponCode, LocalDate expirationDate, LocalDate today) {
        if (!couponPolicy.isKnownCoupon(couponCode)) {
            return "DISCOUNT_NOT_ALLOWED";
        }

        if (couponPolicy.isExpired(expirationDate, today)) {
            return "DISCOUNT_NOT_ALLOWED";
        }

        if (couponPolicy.isEnterpriseOnly(couponCode)
                && !enterpriseCustomerPolicy.isEnterpriseCustomer(customerId)) {
            return "DISCOUNT_NOT_ALLOWED";
        }

        return "DISCOUNT_ALLOWED";
    }
}
