package com.example.Loan.authentication.repository;

import com.example.Loan.authentication.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RoleRepository extends JpaRepository<Role, Long> {
//    List<Role> findByPriorityGreaterThanAndParent(Integer priority, List<Integer> roles);

    @Query("""
    SELECT r FROM Role r
    WHERE r.priority > :priority
    AND r.department IN :departments
""")
    List<Role> findLowLevelRolesByUserRoles(Integer priority, List<String> departments);
}
