package com.example.Loan.security.authorization;

import com.example.Loan.security.UtilsSecurity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * ABAC service for User-scoped permission checks.
 *
 * The BFF no longer has a local User table — identity is managed by user-service.
 * The authenticated principal is the JWT subject (a UUID string).
 * Role information comes from JWT-derived GrantedAuthority entries.
 */
@Service("userSec")
@Slf4j
public class UserSecurityService {

    public boolean canListView(Authentication auth) {
        return UtilsSecurity.isAdmin(auth) || UtilsSecurity.isManager(auth);
    }

    public boolean canView(Authentication auth, Long userId) {
        // Staff with admin/manager role can view anyone; ownership check removed
        // because userId is now a UUID in user-service — Long ids no longer apply.
        return UtilsSecurity.isAdmin(auth) || UtilsSecurity.isManager(auth);
    }

    public boolean canUpdate(Authentication auth, Long userId) {
        return canView(auth, userId);
    }

    public boolean canDelete(Authentication auth, Long userId) {
        return UtilsSecurity.isAdmin(auth);
    }
}
