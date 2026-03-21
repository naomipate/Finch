package com.Finch.FinchAPI.security;

import com.Finch.FinchAPI.exceptions.ValidationException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.springframework.stereotype.Service;

@Service
public class TokenService {
    public String issueToken(Long userId, String email) {
        String payload = userId + ":" + email;
        return Base64.getUrlEncoder().encodeToString(payload.getBytes(StandardCharsets.UTF_8));
    }

    public Long parseUserId(String token) {
        try {
            String decoded = new String(Base64.getUrlDecoder().decode(token), StandardCharsets.UTF_8);
            String[] parts = decoded.split(":", 2);
            return Long.parseLong(parts[0]);
        } catch (RuntimeException exception) {
            throw new ValidationException("Invalid authentication token");
        }
    }
}
