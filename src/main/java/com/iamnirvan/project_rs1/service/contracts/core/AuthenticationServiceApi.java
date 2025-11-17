package com.iamnirvan.project_rs1.service.contracts.core;

import com.iamnirvan.project_rs1.data.models.dto.request.core.AuthenticationRequest;
import com.iamnirvan.project_rs1.data.models.dto.request.core.RefreshTokenRequest;
import com.iamnirvan.project_rs1.data.models.dto.response.core.AuthenticationResponse;

public interface AuthenticationServiceApi {
    AuthenticationResponse authenticate(AuthenticationRequest authenticationRequest);

    AuthenticationResponse refreshToken(RefreshTokenRequest refreshTokenRequest);

    void logout(RefreshTokenRequest refreshTokenRequest);
}
