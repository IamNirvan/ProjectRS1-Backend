package com.iamnirvan.project_rs1.service.impl.core;

import com.iamnirvan.project_rs1.repository.core.UserRepository;
import com.iamnirvan.project_rs1.service.contracts.core.UserServiceApi;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService, UserServiceApi {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findUserByEmail(username).orElseThrow(
                () -> new UsernameNotFoundException(String.format("User with email %s not found", username))
        );
    }
}
