package com.example.loginapp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/send-otp").permitAll()
                    .requestMatchers("/api/auth/verify-otp").permitAll()
                    .requestMatchers("/api/payments/razorpay/**").permitAll()
                    .anyRequest().permitAll()
            );

        return http.build();
    }
}
