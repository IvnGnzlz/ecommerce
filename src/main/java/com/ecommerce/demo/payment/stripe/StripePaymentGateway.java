package com.ecommerce.demo.payment.stripe;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.ecommerce.demo.payment.dto.PaymentSession;
import com.ecommerce.demo.payment.gateway.IPaymentGateway;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class StripePaymentGateway implements IPaymentGateway {

    @Override
    public PaymentSession createCheckoutSession(UUID orderId, BigDecimal amount, String currency, String description) {

        return PaymentSession.builder()
                .sessionId("proof")
                .paymentUrl("https://checkout.stripe.com/test")
                .build();

    }
}
        



