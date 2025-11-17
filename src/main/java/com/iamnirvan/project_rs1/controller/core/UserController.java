package com.iamnirvan.project_rs1.controller.core;

import com.iamnirvan.project_rs1.data.models.dto.request.core.CreateUserRequest;
import com.iamnirvan.project_rs1.data.models.dto.request.core.FilterUserRequest;
import com.iamnirvan.project_rs1.data.models.dto.request.core.RefreshTokenRequest;
import com.iamnirvan.project_rs1.data.models.dto.request.core.UpdateUserRequest;
import com.iamnirvan.project_rs1.data.models.dto.response.core.AuthenticationResponse;
import com.iamnirvan.project_rs1.data.models.dto.response.core.CreateUserResponse;
import com.iamnirvan.project_rs1.data.models.dto.response.core.GetUserResponse;
import com.iamnirvan.project_rs1.data.models.dto.response.core.UpdateUserResponse;
import com.iamnirvan.project_rs1.service.impl.core.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.query.SortDirection;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<CreateUserResponse> createUser(@RequestBody @Valid CreateUserRequest request) {
        return ResponseEntity.ok(userService.createUser(request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UpdateUserResponse> updateUser(
            @PathVariable("id") Long userId,
            @RequestBody @Valid UpdateUserRequest request
    ) {
        return ResponseEntity.ok(userService.updateUser(userId, request));
    }

    @PostMapping("/fetch-all")
    public ResponseEntity<List<GetUserResponse>> fetchUsers(
            @RequestBody(required = false) FilterUserRequest filter,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") Sort.Direction sortOrder
    ) {
        final Pageable pageable = PageRequest.of(page, size).withSort(sortOrder, sortBy);
        final List<GetUserResponse> users = userService.getAllUsers(filter, pageable);

        if (users.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(users);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void logout(@PathVariable("id") Long userId) {
        userService.deleteUser(userId);
    }
}
