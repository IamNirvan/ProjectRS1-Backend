package com.iamnirvan.project_rs1.service.contracts.core;

import com.iamnirvan.project_rs1.data.entity.core.RefreshToken;
import com.iamnirvan.project_rs1.data.entity.core.User;

public interface RefreshTokenServiceApi {
    RefreshToken revokeAllAndCreateNewRefreshToken(String username);

    RefreshToken revokeAllAndCreateNewRefreshToken(User user);

    void verifyExpiration(RefreshToken token);

    void revokeToken(String token);
}
