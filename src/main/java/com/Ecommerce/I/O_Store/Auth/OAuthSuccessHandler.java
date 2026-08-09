package com.Ecommerce.I.O_Store.Auth;

import com.Ecommerce.I.O_Store.Entity.UserEntity;
import com.Ecommerce.I.O_Store.Enums.AuthProvider;
import com.Ecommerce.I.O_Store.Enums.Role;
import com.Ecommerce.I.O_Store.Repository.UserRepository;
import com.Ecommerce.I.O_Store.Security.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class OAuthSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication)
            throws IOException {

        OAuth2User oauthUser = (OAuth2User)authentication.getPrincipal();

        String email = oauthUser.getAttribute("email");

        String name = oauthUser.getAttribute("name");

        UserEntity user =
                userRepository
                        .findByEmail(email)
                        .orElseGet(() -> {

                            UserEntity newUser =
                                    UserEntity.builder()
                                            .name(name)
                                            .email(email)
                                            .role(Role.CUSTOMER)
                                            .active(true)
                                            .authProvider(AuthProvider.GOOGLE)
                                            .createdAt(LocalDateTime.now())
                                            .build();

                            return userRepository.save(newUser);
                        });

        String token = jwtService.generateToken(user);

        response.sendRedirect("http://localhost:3000/oauth-success?token=" + token);
    }
}
