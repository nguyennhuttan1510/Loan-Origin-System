package com.example.Loan.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

/**
 * Utility methods for role checks against the authenticated principal.
 *
 * Since the BFF is now stateless (no local User entity), roles are read from
 * the JWT-derived GrantedAuthority list on the Authentication object.
 */
public class UtilsSecurity {

    public static boolean isAdmin(Authentication auth) {
        return hasAnyAuthority(auth, "ROLE_ADMIN", "ROLE_SUPER_ADMIN");
    }

    public static boolean isManager(Authentication auth) {
        return auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(a -> a.contains("_MANAGER"));
    }

    public static boolean hasAnyAuthority(Authentication auth, String... authorities) {
        Collection<? extends GrantedAuthority> granted = auth.getAuthorities();
        for (String authority : authorities) {
            for (GrantedAuthority ga : granted) {
                if (ga.getAuthority().equals(authority)) return true;
            }
        }
        return false;
    }
}
