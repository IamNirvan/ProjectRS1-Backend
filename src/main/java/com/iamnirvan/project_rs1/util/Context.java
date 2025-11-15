package com.iamnirvan.project_rs1.util;

import lombok.extern.log4j.Log4j2;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

@Log4j2
public class Context {
    public static String getCurrentUser() throws RuntimeException {
        try {
            final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.isAuthenticated()
                    && !(authentication instanceof AnonymousAuthenticationToken)
                    && authentication.getPrincipal() instanceof UserDetails) {
                return ((UserDetails) authentication.getPrincipal()).getUsername();
            }

            throw new RuntimeException("No authenticated user found");
        } catch (RuntimeException e) {
            log.error("failed to extract current user from security context: {}", e.getMessage());
            throw e;
        }
    }
}
