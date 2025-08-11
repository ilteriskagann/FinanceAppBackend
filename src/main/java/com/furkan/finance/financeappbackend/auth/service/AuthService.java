package com.furkan.finance.financeappbackend.auth.service;

import com.furkan.finance.financeappbackend.auth.dto.*;
import com.furkan.finance.financeappbackend.auth.model.AppUser;
import com.furkan.finance.financeappbackend.auth.repository.AppUserRepository;
import com.furkan.finance.financeappbackend.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public void register(RegisterRequest request) {
        AppUser user = new AppUser(request.getEmail(), passwordEncoder.encode(request.getPassword()), "USER");
        userRepository.save(user);
    }

    public AuthResponse login(LoginRequest request) {
        var user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Şifre hatalı");
        }

        String token = jwtUtil.generateToken(user);
        return new AuthResponse(token);
    }
}