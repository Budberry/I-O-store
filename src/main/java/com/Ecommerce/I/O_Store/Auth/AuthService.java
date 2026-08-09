package com.Ecommerce.I.O_Store.Auth;

import com.Ecommerce.I.O_Store.Auth.AuthDTOs.LoginRequest;
import com.Ecommerce.I.O_Store.DTO.CustomerRegisterRequestDto;
import com.Ecommerce.I.O_Store.Entity.UserEntity;
import com.Ecommerce.I.O_Store.Enums.Role;
import com.Ecommerce.I.O_Store.Repository.UserRepository;
import com.Ecommerce.I.O_Store.Security.JwtService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    public String login(LoginRequest request) {

    UserEntity user =
            userRepository
                    .findByEmail(request.getEmail())
                    .orElseThrow();

    if (!passwordEncoder.matches(
            request.getPassword(),
            user.getPassword())) {

                throw new RuntimeException("Invalid credentials");
    }

    return jwtService.generateToken(user);
}

    @Transactional
    public String registerCustomer(CustomerRegisterRequestDto dto) {

        if(userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        UserEntity customer =
                UserEntity.builder()
                        .name(dto.getName())
                        .email(dto.getEmail())
                        .mobile(dto.getMobile())
                        .password(passwordEncoder.encode(dto.getPassword()))
                        .role(Role.CUSTOMER)
                        .active(true)
                        .createdAt(LocalDateTime.now())
                        .build();

        userRepository.save(customer);
        return "Customer Registered";
    }
}