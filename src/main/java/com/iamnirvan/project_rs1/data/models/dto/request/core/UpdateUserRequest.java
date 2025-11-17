package com.iamnirvan.project_rs1.data.models.dto.request.core;

import com.iamnirvan.project_rs1.annotations.ValidateEmailAddressFormat;
import com.iamnirvan.project_rs1.annotations.ValidatePasswordFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class UpdateUserRequest {
    @ValidateEmailAddressFormat
    private String email;
    @ValidatePasswordFormat
    private String password;
    private Long roleId;
}
