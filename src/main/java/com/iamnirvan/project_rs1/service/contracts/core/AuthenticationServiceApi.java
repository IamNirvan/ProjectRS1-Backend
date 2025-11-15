package com.iamnirvan.project_rs1.service.contracts.core;

import com.iamnirvan.project_rs1.data.models.dto.request.AuthenticationRequest;
import com.iamnirvan.project_rs1.data.models.dto.request.RefreshTokenRequest;
import com.iamnirvan.project_rs1.data.models.dto.response.AuthenticationResponse;

public interface AuthenticationServiceApi {
    AuthenticationResponse authenticate(AuthenticationRequest authenticationRequest);
    AuthenticationResponse refreshToken(RefreshTokenRequest refreshTokenRequest);
    void logout(RefreshTokenRequest refreshTokenRequest);
}
