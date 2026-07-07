package com.ecommerce.demo.payment.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentSession {

    private String sessionId;

    private String paymentUrl;

}
