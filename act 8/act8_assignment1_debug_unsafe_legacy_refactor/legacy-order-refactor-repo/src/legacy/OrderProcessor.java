package com.enterprise.order.legacy;

import com.enterprise.order.domain.OrderValidationPolicy;
import com.enterprise.order.domain.DuplicateOrderPolicy;
import com.enterprise.order.payment.PaymentConfirmationClient;
import com.enterprise.order.logging.OrderLogger;

public class OrderProcessor {
    private final OrderValidationPolicy validationPolicy;
    private final DuplicateOrderPolicy duplicateOrderPolicy;
    private final PaymentConfirmationClient paymentClient;
    private final OrderLogger logger;

    public OrderProcessor(OrderValidationPolicy validationPolicy,
                          DuplicateOrderPolicy duplicateOrderPolicy,
                          PaymentConfirmationClient paymentClient,
                          OrderLogger logger) {
        this.validationPolicy = validationPolicy;
        this.duplicateOrderPolicy = duplicateOrderPolicy;
        this.paymentClient = paymentClient;
        this.logger = logger;
    }

    public String process(String orderId, int amountCents, String customerId) {
        if (orderId == null || customerId == null) {
            logger.logRejected("ORDER_INVALID_NULL");
            return "ORDER_INVALID_NULL";
        }

        if (!validationPolicy.isValidAmount(amountCents)) {
            logger.logRejected("ORDER_INVALID_AMOUNT");
            return "ORDER_INVALID_AMOUNT";
        }

        if (duplicateOrderPolicy.isDuplicate(orderId)) {
            logger.logRejected("ORDER_DUPLICATE");
            return "ORDER_DUPLICATE";
        }

        boolean confirmed = paymentClient.confirmWithRetry(orderId);
        if (!confirmed) {
            logger.logRejected("ORDER_PAYMENT_CONFIRMATION_FAILED");
            return "ORDER_PAYMENT_CONFIRMATION_FAILED";
        }

        logger.logAccepted("ORDER_ACCEPTED");
        return "ORDER_ACCEPTED";
    }
}
