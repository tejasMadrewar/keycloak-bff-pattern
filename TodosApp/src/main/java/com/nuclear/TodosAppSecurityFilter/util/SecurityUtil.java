package com.nuclear.TodosAppSecurityFilter.util;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SecurityUtil {

    static public String getCurrentUsername() {
        return getCurrentAuthentication().getName();
    }

    static public Authentication getCurrentAuthentication() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

    static public List<String> getCurrentUsersAuthorities() {

        Authentication authentication = getCurrentAuthentication();
        if (authentication instanceof AbstractAuthenticationToken token) {
            return token.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
        } else {
            return List.of();
        }
    }


}
