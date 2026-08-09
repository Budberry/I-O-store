package com.Ecommerce.I.O_Store.Security;

import com.Ecommerce.I.O_Store.Auth.OAuthSuccessHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtFilter;
    private final OAuthSuccessHandler oauthSuccessHandler;
    private final CorsConfigurationSource corsConfigurationSource;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        return http
        .csrf(csrf -> csrf.disable())
        .cors(cors -> {})

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers("/auth/**").permitAll()

                        .requestMatchers("/admin/create-admin").hasRole("SUPER_ADMIN")

                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        .requestMatchers("/admin/audit-logs").hasRole("ADMIN")

                        .requestMatchers("/merchant/**").hasRole("MERCHANT")

                        .requestMatchers("/customer/**").hasRole("CUSTOMER")

                        .requestMatchers("/merchant-request/**").permitAll()

                        .requestMatchers("/merchant/images/**").hasRole("MERCHANT")

                        .requestMatchers(HttpMethod.GET, "/products/**").permitAll()

                        .requestMatchers("/cart/**").permitAll()

                        .requestMatchers("/payments/**").hasRole("CUSTOMER")

                        .requestMatchers("/otp/**").permitAll()

                        .requestMatchers("/oauth2/**", "/login/**").permitAll()

                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        .requestMatchers(HttpMethod.OPTIONS,"/**").permitAll()

                        .requestMatchers("/auth/**").permitAll()

                        .requestMatchers("/otp/**").permitAll()

                        .anyRequest()
                        .authenticated()
                )
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                // .oauth2Login(oauth ->
                //         oauth.successHandler(oauthSuccessHandler))
                .build();
    }
}