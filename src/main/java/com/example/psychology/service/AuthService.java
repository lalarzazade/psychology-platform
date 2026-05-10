package com.example.psychology.service;

import com.example.psychology.dto.AuthResponse;
import com.example.psychology.dto.LoginRequest;
import com.example.psychology.dto.RegisterPsyRequest;
import com.example.psychology.dto.RegisterRequest;
import com.example.psychology.util.enums.Role;
import com.example.psychology.entity.User;
import com.example.psychology.repository.UserRepository;
import com.example.psychology.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request){

        if (userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Bu email artiq qeydiyyatdan kecib");
        }

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .role(Role.USER)
                .build();

        userRepository.save(user);

        String token = jwtService.generateToken(user.getEmail());

        return AuthResponse.builder()
                .token(token)
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }

    public  AuthResponse registerPsychologist(RegisterPsyRequest request){
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Bu email artıq qeydiyyatdan keçib");
        }

        User psychologist = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .role(Role.PSYCHOLOGIST)
                .build();

        userRepository.save(psychologist);

        String token = jwtService.generateToken(psychologist.getEmail());

        return AuthResponse.builder()
                .token(token)
                .email(psychologist.getEmail())
                .role(psychologist.getRole())
                .build();
    }


    public AuthResponse login(LoginRequest request){

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("İstifadəçi tapılmadı"));

        String token = jwtService.generateToken(user.getEmail());

        return AuthResponse.builder()
                .token(token)
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }

}
