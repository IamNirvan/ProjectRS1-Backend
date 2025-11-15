package com.iamnirvan.project_rs1.service.contracts.core;

import org.springframework.security.core.userdetails.UserDetails;

public interface JwtServiceApi {
    String generateAccessToken(String username, String roleName);
    String generateRefreshToken(String username);
    String extractUsername(String token);
    boolean isTokenValid(String token, UserDetails userDetails);
}
