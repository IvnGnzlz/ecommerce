package com.ecommerce.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(
                        SessionCreationPolicy.STATELESS))
                        
                .authorizeHttpRequests(auth -> auth

                                .requestMatchers(
                                                "/api/auth/**",
                                                "/swagger-ui/**",
                                                "/v3/api-docs/**")
                                .permitAll()

                                .requestMatchers(HttpMethod.GET, "/api/products/**")
                                .hasAnyRole("ADMIN", "CUSTOMER")

                                .requestMatchers(HttpMethod.POST, "/api/products/**")
                                .hasRole("ADMIN")

                                .requestMatchers(HttpMethod.PUT, "/api/products/**")
                                .hasRole("ADMIN")

                                .requestMatchers(HttpMethod.DELETE, "/api/products/**")
                                .hasRole("ADMIN")

                                .requestMatchers("/api/files/**")
                                .authenticated()

                                .anyRequest()
                                .authenticated()

                )

                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)

                .build();

    }
}
