package com.example.Loan.security.authorization;

import com.example.Loan.loan.repository.LoanApplicationRepository;
import com.example.Loan.security.UtilsSecurity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * ABAC service for Loan/Application-scoped permission checks.
 *
 * The BFF no longer has a local User entity — the authenticated principal is a
 * UUID string (JWT subject from user-service).  Role checks use GrantedAuthority
 * entries derived from the JWT "roles" claim.
 */
@Service("applicationSec")
@RequiredArgsConstructor
@Slf4j
public class LoanSecurityService {

    private final LoanApplicationRepository applicationRepository;

    public boolean canView(Authentication auth, Long applicationId) {
        if (UtilsSecurity.isAdmin(auth)) return true;
        return isAssigned(applicationId, principalId(auth));
    }

    public boolean canUpdate(Authentication auth, Long applicationId) {
        if (UtilsSecurity.isAdmin(auth)) return true;
        return isAssigned(applicationId, principalId(auth));
    }

    public boolean canDelete(Authentication auth, Long applicationId) {
        return UtilsSecurity.isAdmin(auth);
    }

    public boolean canApprove(Authentication auth, Long applicationId) {
        if (UtilsSecurity.isAdmin(auth)) return true;
        return UtilsSecurity.isManager(auth);
    }

    public boolean canAssign(Authentication auth, Long applicationId) {
        return UtilsSecurity.isAdmin(auth) || UtilsSecurity.isManager(auth);
    }

    // ── Private helpers ─────────────────────────────────────

    private boolean isAssigned(Long applicationId, UUID staffId) {
        return applicationRepository.existsByIdAndCreatedBy(applicationId, staffId);
    }

    /** The JWT subject is the user-service UUID of the authenticated principal. */
    private UUID principalId(Authentication auth) {
        try {
            return UUID.fromString(auth.getName());
        } catch (IllegalArgumentException e) {
            log.warn("Principal name is not a UUID: {}", auth.getName());
            return null;
        }
    }
}
