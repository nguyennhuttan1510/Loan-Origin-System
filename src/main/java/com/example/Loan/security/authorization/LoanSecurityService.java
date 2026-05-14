package com.example.Loan.security.authorization;


import com.example.Loan.loan.repository.LoanApplicationRepository;
import com.example.Loan.security.UtilsSecurity;
import com.example.Loan.user.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service("applicationSec")   // bean name dùng trong @PreAuthorize SpEL
@RequiredArgsConstructor
@Slf4j
public class LoanSecurityService {

    private final LoanApplicationRepository applicationRepository;

    // ── Kiểm tra quyền theo action ──────────────────────────

    public boolean canView(Authentication auth, Long applicationId) {
        User user = principal(auth);
        if (UtilsSecurity.isAdmin(user)) return true;                     // Admin bypass
        return isAssigned(applicationId, user.getId());      // Được giao item
//                || isSameDepartmentLoan(applicationId, user);          // Cùng phòng ban
    }

    public boolean canUpdate(Authentication auth, Long applicationId) {
        User user = principal(auth);
        if (UtilsSecurity.isAdmin(user)) return true;
        return isAssigned(applicationId, user.getId());            // Chỉ người được giao
    }

    public boolean canDelete(Authentication auth, Long applicationId) {
        User user = principal(auth);
        return UtilsSecurity.isAdmin(user);                               // Chỉ Admin
    }

    public boolean canApprove(Authentication auth, Long applicationId) {
        User user = principal(auth);
        if (UtilsSecurity.isAdmin(user)) return true;
        // Phải có role APPROVER trong assignment + có role MANAGER
        return UtilsSecurity.isManager(user);
    }

    public boolean canAssign(Authentication auth, Long applicationId) {
        User user = principal(auth);
        return UtilsSecurity.isAdmin(user) || UtilsSecurity.isManager(user);
    }

    // ── Private helpers ─────────────────────────────────────

    private boolean isAssigned(Long applicationId, Long userId) {
        var result = applicationRepository.existsByIdAndAssignedTo_Id(applicationId, userId);
        System.out.print(result);
        return result;
    }

//    private boolean hasAssignmentRole(Long applicationId, Long userId) {
//        return applicationRepository.findActiveAssignment(applicationId, userId, "APPROVER").isPresent();
//    }

//    private boolean isSameDepartmentLoan(Long applicationId, User user) {
//        return applicationRepository.findById(applicationId)
//                .map(loan -> loan.getDepartment().name().equals(user.getDepartment()))
//                .orElse(false);
//    }

    private User principal(Authentication auth) {
        return (User) auth.getPrincipal();
    }
}