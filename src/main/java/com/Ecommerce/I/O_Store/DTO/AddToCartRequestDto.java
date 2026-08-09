package com.Ecommerce.I.O_Store.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddToCartRequestDto {

    private String sessionId;

    private Long productId;

    private Integer quantity;
}
