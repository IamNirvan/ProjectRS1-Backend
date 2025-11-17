package com.iamnirvan.project_rs1.service.contracts.core;

import com.iamnirvan.project_rs1.data.models.dto.request.core.CreateUserRequest;
import com.iamnirvan.project_rs1.data.models.dto.request.core.FilterUserRequest;
import com.iamnirvan.project_rs1.data.models.dto.request.core.UpdateUserRequest;
import com.iamnirvan.project_rs1.data.models.dto.response.core.CreateUserResponse;
import com.iamnirvan.project_rs1.data.models.dto.response.core.GetUserResponse;
import com.iamnirvan.project_rs1.data.models.dto.response.core.UpdateUserResponse;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserServiceApi {
    CreateUserResponse createUser(@NotNull CreateUserRequest request);
    UpdateUserResponse updateUser(@NotNull Long userId, @NotNull UpdateUserRequest request);
    List<GetUserResponse> getAllUsers(FilterUserRequest filter, @NotNull Pageable pageable);
    void deleteUser(@NotNull Long userId);
}
