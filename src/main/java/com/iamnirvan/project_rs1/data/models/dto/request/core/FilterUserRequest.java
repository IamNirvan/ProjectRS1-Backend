package com.iamnirvan.project_rs1.data.models.dto.request.core;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class FilterUserRequest {
    private String email;
    private String roleId;
}
