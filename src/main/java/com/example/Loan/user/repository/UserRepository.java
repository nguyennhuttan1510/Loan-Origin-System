package com.example.Loan.user.repository;

import com.example.Loan.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Boolean existsUserByPhoneNumberAndNationalId(String phoneNumber, String nationalId);

    User findByPhoneNumberAndNationalId(String phoneNumber, String nationalId);

    User findByUsername(String username);

    @Query("""
    SELECT DISTINCT u
    FROM User u
    JOIN u.roles r
    WHERE r.priority > :priority
      AND r.department IN :departments
""")
    List<User> findStaffWithLowLevelRole(
            Integer priority,
            List<String> departments
    );
}
