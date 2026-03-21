package com.Finch.FinchAPI.services;

import com.Finch.FinchAPI.domain.User;
import com.Finch.FinchAPI.dto.auth.AuthResponse;
import com.Finch.FinchAPI.dto.auth.LoginRequest;
import com.Finch.FinchAPI.dto.auth.RegisterRequest;
import com.Finch.FinchAPI.exceptions.ConflictException;
import com.Finch.FinchAPI.exceptions.ValidationException;
import com.Finch.FinchAPI.repositories.UserRepository;
import com.Finch.FinchAPI.security.TokenService;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final TokenService tokenService;

    public AuthService(UserRepository userRepository, TokenService tokenService) {
        this.userRepository = userRepository;
        this.tokenService = tokenService;
    }

    public AuthResponse register(RegisterRequest request) {
        validateRegisterRequest(request);
        userRepository.findByEmail(request.getEmail()).ifPresent(user -> {
            throw new ConflictException("Email is already registered");
        });

        User user = new User(null, request.getUsername(), request.getEmail(), request.getPassword());
        User savedUser = userRepository.save(user);
        return buildAuthResponse(savedUser);
    }

    public AuthResponse login(LoginRequest request) {
        if (request.getEmail() == null || request.getPassword() == null) {
            throw new ValidationException("Email and password are required");
        }

        User user = userRepository.findByEmail(request.getEmail())
                .filter(existing -> existing.getPassword().equals(request.getPassword()))
                .orElseThrow(() -> new ValidationException("Invalid email or password"));
        return buildAuthResponse(user);
    }

    private void validateRegisterRequest(RegisterRequest request) {
        if (request.getUsername() == null || request.getUsername().isBlank()) {
            throw new ValidationException("Username is required");
        }
        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new ValidationException("Email is required");
        }
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new ValidationException("Password is required");
        }
    }

    private AuthResponse buildAuthResponse(User user) {
        String token = tokenService.issueToken(user.getId(), user.getEmail());
        return new AuthResponse(user.getId(), user.getEmail(), token);
    }
}
