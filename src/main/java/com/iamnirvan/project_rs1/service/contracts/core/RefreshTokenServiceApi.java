package com.iamnirvan.project_rs1.service.contracts.core;

import com.iamnirvan.project_rs1.data.entity.core.RefreshToken;
import com.iamnirvan.project_rs1.data.entity.core.User;

import java.util.Optional;

public interface RefreshTokenServiceApi {
    RefreshToken revokeAllAndCreateNewRefreshToken(String username);
    RefreshToken revokeAllAndCreateNewRefreshToken(User user);
    Optional<RefreshToken> findByToken(String token);
    void verifyExpiration(RefreshToken token);
    void revokeToken(String token);
}
