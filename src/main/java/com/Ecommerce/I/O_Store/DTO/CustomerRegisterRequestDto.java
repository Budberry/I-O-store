package com.Ecommerce.I.O_Store.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerRegisterRequestDto {

    private String name;

    private String email;

    private String mobile;

    private String password;
}
