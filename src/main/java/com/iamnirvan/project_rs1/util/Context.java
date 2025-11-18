package com.iamnirvan.project_rs1.util;

import com.iamnirvan.project_rs1.exception.UnauthorizedException;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

@Log4j2
public class Context {
    public static String getCurrentUser() {
        try {
            final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.isAuthenticated()
                    && !(authentication instanceof AnonymousAuthenticationToken)
                    && authentication.getPrincipal() instanceof UserDetails) {
                return ((UserDetails) authentication.getPrincipal()).getUsername();
            }

            throw new UnauthorizedException("No authenticated user found");
        } catch (UnauthorizedException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to extract current user from security context: {}", e.getMessage());
            throw new UnauthorizedException("Failed to retrieve authenticated user", e);
        }
    }
}
