package com.example.Loan.user.model;

import com.example.Loan.authentication.model.Permission;
import com.example.Loan.authentication.model.Role;
import com.example.Loan.user.dto.UserRequest;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.HashSet;
import java.util.Set;

import static org.hibernate.validator.internal.util.Contracts.assertTrue;

@Entity
@Table(name = "user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private UserType type = UserType.CLIENT;

    @Column(nullable = false, length = 50)
    private String national;

    @Column(nullable = false, length = 50, unique = true)
    private String nationalId;

    @Column(nullable = false, length = 20, unique = true)
    private String phoneNumber;

    @Column( length = 20)
    private String department;

    @Column(nullable = false, length = 50, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private Boolean active = true;

    // 🔥 Many-to-Many với Role
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();


    // ==================== ENUMS ====================

    public enum Department {
        CREDIT, RISK, OPERATION, SALES, NONE
    }

    @Getter
    public enum UserType {
        STAFF("nhân viên nội bộ"),
        ADMIN("người điều hành"),
        CLIENT("khách hàng");

        private final String vietnameseName;

        UserType (String vietnameseName) {
            this.vietnameseName = vietnameseName;
        }

    }

    // ==================== HELPER METHOD ================

    public void createUser(UserRequest userRequest) {
        this.name = userRequest.getCustomerName();
        this.phoneNumber  = userRequest.getPhoneNumber();
        this.national = userRequest.getNational();
        this.nationalId = userRequest.getNationalId();
        this.type = userRequest.getType();
        this.username = userRequest.getPhoneNumber();
    }

    public Integer getHighestPriorityRole() {
        return roles.stream().map(Role::getPriority).min(Integer::compareTo).orElseThrow();
    }

}
