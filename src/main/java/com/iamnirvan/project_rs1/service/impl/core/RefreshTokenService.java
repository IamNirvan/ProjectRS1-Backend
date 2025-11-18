package com.iamnirvan.project_rs1.service.impl.core;

import com.iamnirvan.project_rs1.data.entity.core.RefreshToken;
import com.iamnirvan.project_rs1.data.entity.core.User;
import com.iamnirvan.project_rs1.exception.ResourceNotFoundException;
import com.iamnirvan.project_rs1.exception.TokenExpiredException;
import com.iamnirvan.project_rs1.repository.core.RefreshTokenRepository;
import com.iamnirvan.project_rs1.repository.core.UserRepository;
import com.iamnirvan.project_rs1.service.contracts.core.JwtServiceApi;
import com.iamnirvan.project_rs1.service.contracts.core.RefreshTokenServiceApi;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Log4j2
public class RefreshTokenService implements RefreshTokenServiceApi {
    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtServiceApi jwtService;
    private final UserRepository userRepository;
    @Value("${jwt.refresh-token-expiration}")
    private Long refreshTokenDuration;

    @Override
    @Transactional
    public RefreshToken revokeAllAndCreateNewRefreshToken(String username) {
        User user = userRepository.findUserByEmail(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", String.format("email %s", username)));

        return doRevokeAllAndCreateNewRefreshToken(user);
    }

    @Override
    public RefreshToken revokeAllAndCreateNewRefreshToken(User user) {
        return doRevokeAllAndCreateNewRefreshToken(user);
    }

    @Override
    public void verifyExpiration(RefreshToken token) {
        if (token.getExpiration().compareTo(Instant.now()) < 0) {
            log.debug("Refresh token expired: {}", token.getToken());
            refreshTokenRepository.delete(token);
            throw new TokenExpiredException("Refresh token has expired. Please login again.");
        }
    }

    @Override
    public void revokeToken(String token) {
        final Optional<RefreshToken> refreshTokenOptional = refreshTokenRepository.findByToken(token);
        if (refreshTokenOptional.isPresent()) {
            final RefreshToken refreshToken = refreshTokenOptional.get();
            refreshToken.setRevoked(true);
            refreshTokenRepository.save(refreshToken);
            log.debug("Refresh token revoked: {}", token);
        } else {
            log.debug("Refresh token not found for revocation: {}", token);
        }
    }

    private RefreshToken doRevokeAllAndCreateNewRefreshToken(User user) {
        refreshTokenRepository.revokeAllByUserId(user.getId());

        final String token = jwtService.generateRefreshToken(user.getUsername());

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        refreshToken.setExpiration(Instant.now().plusMillis(refreshTokenDuration));
        refreshToken.setToken(token);

        return refreshTokenRepository.save(refreshToken);
    }
}
