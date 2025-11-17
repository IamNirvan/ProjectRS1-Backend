package com.iamnirvan.project_rs1.data.models.dto.request.core;

import com.iamnirvan.project_rs1.annotations.ValidateEmailAddressFormat;
import com.iamnirvan.project_rs1.annotations.ValidatePasswordFormat;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class CreateUserRequest {
    @NotNull(message = "tenantId is required")
    private Long tenantId;
    @NotNull(message = "email is required")
    @ValidateEmailAddressFormat
    private String email;
    @NotNull(message = "password is required")
    @ValidatePasswordFormat
    private String password;
    @NotNull(message = "role is required")
    private Long roleId;
}
