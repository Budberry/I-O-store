package com.Ecommerce.I.O_Store.Auth.AuthDTOs;

import lombok.Data;

@Data
public class LoginRequest {

    private String email;

    private String password;
}
