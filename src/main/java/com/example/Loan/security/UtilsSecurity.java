package com.example.Loan.security;

import com.example.Loan.authentication.model.Role;
import com.example.Loan.user.model.User;

public class UtilsSecurity {
    public static boolean isAdmin(User user) {
        return user.getRoles().stream()
                .anyMatch(r -> r.getName().equals(Role.RoleName.ROLE_ADMIN.name()) || r.getName().equals(Role.RoleName.ROLE_SUPER_ADMIN.name()));
    }

    public static boolean isManager(User user) {
        return user.getRoles().stream()
                .anyMatch(r -> r.getName().contains("_MANAGER"));
    }
}
