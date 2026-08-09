package com.Ecommerce.I.O_Store.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckoutRequestDto {

    private String sessionId;

    private Long customerId;
}
