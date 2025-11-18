package com.iamnirvan.project_rs1.service.impl.core;

import com.iamnirvan.project_rs1.data.entity.core.Role;
import com.iamnirvan.project_rs1.data.entity.core.Tenant;
import com.iamnirvan.project_rs1.data.entity.core.User;
import com.iamnirvan.project_rs1.data.models.dto.request.core.CreateUserRequest;
import com.iamnirvan.project_rs1.data.models.dto.request.core.FilterUserRequest;
import com.iamnirvan.project_rs1.data.models.dto.request.core.UpdateUserRequest;
import com.iamnirvan.project_rs1.data.models.dto.response.core.CreateUserResponse;
import com.iamnirvan.project_rs1.data.models.dto.response.core.GetUserResponse;
import com.iamnirvan.project_rs1.data.models.dto.response.core.UpdateUserResponse;
import com.iamnirvan.project_rs1.exception.ResourceAlreadyExistsException;
import com.iamnirvan.project_rs1.exception.ResourceNotFoundException;
import com.iamnirvan.project_rs1.repository.core.RoleRepository;
import com.iamnirvan.project_rs1.repository.core.TenantRepository;
import com.iamnirvan.project_rs1.repository.core.UserRepository;
import com.iamnirvan.project_rs1.service.contracts.core.UserServiceApi;
import com.iamnirvan.project_rs1.specifications.UserSpecification;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Log4j2
public class UserService implements UserDetailsService, UserServiceApi {
    private final TenantRepository tenantRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findUserByEmail(username).orElseThrow(
                () -> new UsernameNotFoundException(String.format("User with email %s not found", username))
        );
    }

    /**
     * Creates a new user under a tenant
     *
     * @param request The request object containing user details
     * @return The created user response object
     */
    @Override
    public CreateUserResponse createUser(@NotNull CreateUserRequest request) {
        final Tenant tenant = tenantRepository.findById(request.getTenantId()).orElseThrow(
                () -> new ResourceNotFoundException("Tenant", String.format("id %d", request.getTenantId()))
        );

        final Role role = roleRepository.findById(request.getRoleId()).orElseThrow(
                () -> new ResourceNotFoundException("Role", String.format("id %d", request.getRoleId()))
        );

        userRepository.findUserByEmail(request.getEmail()).ifPresent(user -> {
            throw new ResourceAlreadyExistsException("User", String.format("email %s", request.getEmail()));
        });

        final User user = User.builder()
                .tenant(tenant)
                .role(role)
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        userRepository.save(user);
        log.debug("Created user: {}", user);

        return CreateUserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .role(role.getName())
                .build();
    }

    /**
     * Updates a user's details
     *
     * @param userId  The ID of the user to update
     * @param request The request object containing updated user details
     * @return The updated user response object
     */
    @Override
    public UpdateUserResponse updateUser(@NotNull Long userId, @NotNull UpdateUserRequest request) {
        final User user = userRepository.findById(userId).orElseThrow(
                () -> new ResourceNotFoundException("User", String.format("id %d", userId))
        );

        if (request.getEmail() != null) {
            userRepository.findUserByEmailAndIdNot(request.getEmail(), user.getId()).ifPresent(u -> {
                throw new ResourceAlreadyExistsException("User", String.format("email %s", request.getEmail()));
            });

            user.setEmail(request.getEmail());
        }

        if (request.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        if (request.getRoleId() != null) {
            final Role role = roleRepository.findById(request.getRoleId()).orElseThrow(
                    () -> new ResourceNotFoundException("Role", String.format("id %d", request.getRoleId()))
            );
            user.setRole(role);
        }

        userRepository.save(user);
        log.debug("Updated user: {}", user);

        return UpdateUserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .role(user.getRole().getName())
                .build();
    }

    /**
     * Fetches all the users according to the specified filter and pagination constraints
     *
     * @param filter   The request containing the filter properties
     * @param pageable The object containing pagination information
     * @return A list of users
     */
    @Override
    public List<GetUserResponse> getAllUsers(FilterUserRequest filter, @NotNull Pageable pageable) {
        List<User> users = userRepository.findAll(filter != null ? UserSpecification.userSpecification(filter) : null,
                pageable).getContent();

        return users.stream().map(user ->
                GetUserResponse.builder()
                        .id(user.getId())
                        .email(user.getEmail())
                        .role(user.getRole().getName())
                        .build()
        ).toList();
    }

    /**
     * Delete a user by ID
     *
     * @param userId The ID of the user to delete
     */
    @Override
    public void deleteUser(@NotNull Long userId) {
        final User user = userRepository.findById(userId).orElseThrow(
                () -> new ResourceNotFoundException("User", String.format("id %d", userId))
        );

        userRepository.delete(user);
        log.debug("Deleted user: {}", user);
    }
}
