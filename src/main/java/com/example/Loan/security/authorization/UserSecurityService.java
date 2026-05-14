package com.example.Loan.security.authorization;


import com.example.Loan.authentication.model.Role;
import com.example.Loan.security.UtilsSecurity;
import com.example.Loan.user.model.User;
import com.example.Loan.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("userSec")   // bean name dùng trong @PreAuthorize SpEL
@RequiredArgsConstructor
@Slf4j
public class UserSecurityService {

    private final UserRepository repository;

    // ── Kiểm tra quyền theo action ──────────────────────────

    public boolean canListView(Authentication auth) {
        User user = principal(auth);
        return UtilsSecurity.isAdmin(user) || UtilsSecurity.isManager(user);
    }

    public boolean canView(Authentication auth, Long userId) {
        User user = principal(auth);
        return UtilsSecurity.isAdmin(user) || isHighLevel(userId, user) || isOwner(userId, user);
    }

    public boolean canUpdate(Authentication auth, Long userId) {
        return canView(auth, userId);
    }

    public boolean canDelete(Authentication auth, Long userId) {
        return canView(auth, userId);
    }

//    public boolean canApprove(Authentication auth, Long applicationId) {
//        User user = principal(auth);
//        if (UtilsSecurity.isAdmin(user)) return true;
//        // Phải có role APPROVER trong assignment + có role MANAGER
//        return UtilsSecurity.isManager(user);
//    }
//
//    public boolean canAssign(Authentication auth, Long applicationId) {
//        User user = principal(auth);
//        return UtilsSecurity.isAdmin(user) || UtilsSecurity.isManager(user);
//    }

    // ── Private helpers ─────────────────────────────────────

//    private boolean isAssigned(Long applicationId, Long userId) {
//        var result = applicationRepository.existsByIdAndAssignedTo_Id(applicationId, userId);
//        System.out.print(result);
//        return result;
//    }

    private boolean isHighLevel(Long userId, User user) {
        List<String> departments = user.getRoles().stream().map(Role::getDepartment).toList();
        List<User> users = repository.findStaffWithLowLevelRole(user.getHighestPriorityRole(), departments);
        return users.stream().map(User::getId).toList().contains(userId);
    }

    private boolean isOwner(Long userId, User user) {
        if(user == null) return false;
        return user.getId().equals(userId);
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