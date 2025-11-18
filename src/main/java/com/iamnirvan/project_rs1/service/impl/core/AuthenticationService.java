package com.iamnirvan.project_rs1.service.impl.core;

import com.iamnirvan.project_rs1.data.entity.core.RefreshToken;
import com.iamnirvan.project_rs1.data.entity.core.User;
import com.iamnirvan.project_rs1.data.models.dto.request.core.AuthenticationRequest;
import com.iamnirvan.project_rs1.data.models.dto.request.core.RefreshTokenRequest;
import com.iamnirvan.project_rs1.data.models.dto.response.core.AuthenticationResponse;
import com.iamnirvan.project_rs1.exception.AuthenticationFailedException;
import com.iamnirvan.project_rs1.exception.ResourceNotFoundException;
import com.iamnirvan.project_rs1.exception.TokenExpiredException;
import com.iamnirvan.project_rs1.repository.core.RefreshTokenRepository;
import com.iamnirvan.project_rs1.service.contracts.core.AuthenticationServiceApi;
import com.iamnirvan.project_rs1.service.contracts.core.JwtServiceApi;
import com.iamnirvan.project_rs1.service.contracts.core.RefreshTokenServiceApi;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Log4j2
public class AuthenticationService implements AuthenticationServiceApi {
    private final AuthenticationManager authenticationManager;
    private final JwtServiceApi jwtService;
    private final RefreshTokenServiceApi refreshTokenService;
    private final RefreshTokenRepository refreshTokenRepository;

    /**
     * Authenticates a user using the email and password and manages the security context.
     *
     * @param authenticationRequest The request containing email and password.
     * @return An AuthenticationResponse containing access and refresh tokens along with user details.
     *
     */
    @Override
    public AuthenticationResponse authenticate(AuthenticationRequest authenticationRequest) {
        final String email = authenticationRequest.getEmail();

        try {
            final Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, authenticationRequest.getPassword())
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            final UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            final String username = userDetails.getUsername();
            final String role = userDetails.getAuthorities().iterator().next().getAuthority();

            final String accessToken = jwtService.generateAccessToken(username, role);
            final String refreshToken = refreshTokenService.revokeAllAndCreateNewRefreshToken(username).getToken();

            log.debug("User {} authenticated successfully", username);
            return AuthenticationResponse.builder()
                    .accessToken(accessToken)
                    .refreshToken(refreshToken)
                    .email(username)
                    .role(role)
                    .build();
        } catch (Exception e) {
            log.error("Authentication failed for user {}: {}", email, e.getMessage());
            throw new AuthenticationFailedException("Invalid email or password", e);
        }
    }

    /**
     * Refreshes the access token using a valid refresh token.
     *
     * @param refreshTokenRequest The request containing the refresh token.
     * @return An AuthenticationResponse containing new access and refresh tokens along with user details.
     *
     */
    @Override
    @Transactional
    public AuthenticationResponse refreshToken(RefreshTokenRequest refreshTokenRequest) {
        try {
            final String token = refreshTokenRequest.getToken();
            final RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                    .orElseThrow(() -> new ResourceNotFoundException("Refresh token not found"));

            refreshTokenService.verifyExpiration(refreshToken);

            final User user = refreshToken.getUser();
            final String username = user.getUsername();
            final String role = user.getRole().getName();

            final String newAccessToken = jwtService.generateAccessToken(username, role);
            final String newRefreshToken = refreshTokenService.revokeAllAndCreateNewRefreshToken(user).getToken();

            log.debug("Successfully refreshed token for user {}", username);
            return AuthenticationResponse.builder()
                    .accessToken(newAccessToken)
                    .refreshToken(newRefreshToken)
                    .email(username)
                    .role(role)
                    .build();
        } catch (ResourceNotFoundException | TokenExpiredException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to refresh token: {}", e.getMessage());
            throw new AuthenticationFailedException("Failed to refresh token. Please login again.", e);
        }
    }

    /**
     * Logs out a user by revoking the provided refresh token.
     *
     * @param refreshTokenRequest The request containing the refresh token to be revoked.
     *
     */
    @Transactional
    @Override
    public void logout(RefreshTokenRequest refreshTokenRequest) {
        if (refreshTokenRepository.findByToken(refreshTokenRequest.getToken()).isEmpty()) {
            log.debug("Refresh token not found during logout: {}", refreshTokenRequest.getToken());
            throw new ResourceNotFoundException("Refresh token not found");
        }

        SecurityContextHolder.clearContext();
        refreshTokenService.revokeToken(refreshTokenRequest.getToken());
    }
}
