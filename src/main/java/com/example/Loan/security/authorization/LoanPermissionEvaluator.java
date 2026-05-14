package com.example.Loan.security.authorization;


import com.example.Loan.loan.model.Loan;
import com.example.Loan.user.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.security.access.PermissionEvaluator;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
@RequiredArgsConstructor
@Slf4j
public class LoanPermissionEvaluator implements PermissionEvaluator {

    private final LoanSecurityService loanSecurity;
    private final UserSecurityService userSecurity;

    /**
     * Dùng cho: @PreAuthorize("hasPermission(#id, 'LOAN', 'update')")
     */
    @Override
    public boolean hasPermission(Authentication auth,
                                 @NonNull Serializable targetId,
                                 @NonNull String targetType,
                                 @NonNull Object permission) {
        if (!(auth.getPrincipal() instanceof User)) return false;

        Long id = Long.parseLong(targetId.toString());

        return switch (targetType.toUpperCase()) {
            case "LOAN" -> evaluateLoan(auth, id, permission.toString());
            case "USER" -> evaluateUser(auth, id, permission.toString());
            default -> {
                log.warn("Unknown targetType for ABAC: {}", targetType);
                yield false;
            }
        };
    }

    /**
     * Dùng cho: @PreAuthorize("hasPermission(#loan, 'update')")
     * targetDomain là object đã load
     */
    @Override
    public boolean hasPermission(@NonNull Authentication auth,
                                 @NonNull Object targetDomainObject,
                                 @NonNull Object permission) {

        if (targetDomainObject instanceof Loan loan) {
            return evaluateLoan(auth, loan.getId(), permission.toString());
        }
        if (targetDomainObject instanceof User user) {
            return evaluateUser(auth, user.getId(), permission.toString());
        }
        return false;
    }

    private boolean evaluateLoan(Authentication auth, Long loanId, String action) {
        return switch (action.toLowerCase()) {
            case "view",   "read"   -> loanSecurity.canView(auth, loanId);
            case "update", "write"  -> loanSecurity.canUpdate(auth, loanId);
            case "delete"           -> loanSecurity.canDelete(auth, loanId);
            case "approve"          -> loanSecurity.canApprove(auth, loanId);
            case "assign"           -> loanSecurity.canAssign(auth, loanId);
            default -> {
                log.warn("Unknown action in ABAC: {}", action);
                yield false;
            }
        };
    }

    private boolean evaluateUser(Authentication auth, Long userId, String action) {
        return switch (action.toLowerCase()) {
            case "list_view"   -> userSecurity.canListView(auth);
            case "view",   "read"   -> userSecurity.canView(auth, userId);
            case "update", "write"  -> userSecurity.canUpdate(auth, userId);
            case "delete"           -> userSecurity.canDelete(auth, userId);
            default -> {
                log.warn("Unknown action in ABAC: {}", action);
                yield false;
            }
        };
    }
}
