package com.iamnirvan.project_rs1.data.models.dto.response.core;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class CreateUserResponse {
    private Long id;
    private String email;
    private String role;
}
