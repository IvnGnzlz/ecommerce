package com.ecommerce.demo.auth.service;

import java.util.Set;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.demo.auth.dto.AuthResponse;
import com.ecommerce.demo.auth.dto.LoginRequest;
import com.ecommerce.demo.auth.dto.RegisterRequest;
import com.ecommerce.demo.common.exception.ApiException;
import com.ecommerce.demo.common.exception.UserNotFoundException;
import com.ecommerce.demo.role.entity.Role;
import com.ecommerce.demo.role.entity.RoleType;
import com.ecommerce.demo.role.repository.RoleRepository;
import com.ecommerce.demo.security.JwtService;
import com.ecommerce.demo.user.entity.User;
import com.ecommerce.demo.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;


    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new ApiException("Email ya existente");
        }

        Role customerRole = roleRepository
                .findByName(RoleType.ROLE_CUSTOMER)
                .orElseThrow();

        User user = User.builder()

                .email(request.email())

                .password(
                        passwordEncoder.encode(
                                request.password()))

                .firstName(request.firstName())

                .lastName(request.lastName())

                .enabled(true)

                .roles(Set.of(customerRole))

                .build();

        userRepository.save(user);

        return new AuthResponse(
                user.getId(),
                user.getEmail(),
                "Usuario creado");

    }
    

    public AuthResponse login(LoginRequest request) {
        
        User user = userRepository.findByEmail(request.email()).orElseThrow(() -> new UserNotFoundException(request.email()));

        if(
            !passwordEncoder.matches(
                request.password(),
                user.getPassword())
            ) {
                throw new ApiException("Contraseña incorrecta");
            }

            UserDetails userDetails = userDetailsService
            .loadUserByUsername(
            user.getEmail());
        
        String token = jwtService.generateToken(userDetails);
            
            return new AuthResponse(
                user.getId(),
                user.getEmail(),
                token
            );

    }
}