package com.Ecommerce.I.O_Store.Auth;

import com.Ecommerce.I.O_Store.Auth.AuthDTOs.AuthResponse;
import com.Ecommerce.I.O_Store.Auth.AuthDTOs.LoginRequest;
import com.Ecommerce.I.O_Store.DTO.CustomerRegisterRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        String token = authService.login(request);
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerCustomer(@RequestBody CustomerRegisterRequestDto dto) {

        System.out.println("Registered");
        return ResponseEntity.ok(authService.registerCustomer(dto));
    }
}
