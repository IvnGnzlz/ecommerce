package com.ecommerce.demo.payment.gateway;

import java.math.BigDecimal;
import java.util.UUID;

import com.ecommerce.demo.payment.dto.PaymentSession;

public interface IPaymentGateway {

    PaymentSession createCheckoutSession(
            UUID orderId,
            BigDecimal amount,
            String currency,
            String description);

}
