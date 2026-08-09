package com.Ecommerce.I.O_Store.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequestDto {

    private Long orderId;

    private Long customerId;

    private String paymentGateway;
}
