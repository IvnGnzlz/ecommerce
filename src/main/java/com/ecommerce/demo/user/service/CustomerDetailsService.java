package com.ecommerce.demo.user.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ecommerce.demo.user.entity.User;
import com.ecommerce.demo.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerDetailsService implements UserDetailsService{

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        
        User user = 
            userRepository
            .findByEmail(email)
            .orElseThrow(
                () -> new UsernameNotFoundException("usuario no encontrado")
                );

        return new org.springframework.security.core.userdetails.User(
            user.getEmail(),
            user.getPassword(),
            user.getRoles()
            .stream()
            .map(
                role ->
                new SimpleGrantedAuthority(
                    role.getName().name()
                )
            )
            .toList()
        );
    }
}
