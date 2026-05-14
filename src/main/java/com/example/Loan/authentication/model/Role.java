package com.example.Loan.authentication.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "roles")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false, unique = true)
    private Integer priority;

    @Column(nullable = false)
    private String department;

    // 🔥 parent
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Role parent;

    // 🔥 children
    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL)
    private List<Role> children = new ArrayList<>();

    // 🔥 Many-to-Many với Permission
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "role_permissions",
            joinColumns = @JoinColumn(name = "role_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id")
    )
    private Set<Permission> permissions = new HashSet<>();

    // ============== ENUM ==================

    // RoleName.java
    @Getter
    public enum RoleName {
        ROLE_SUPER_ADMIN(1),
        ROLE_ADMIN(2),
        ROLE_CREDIT_MANAGER(3),
        ROLE_CREDIT_STAFF(4),
        ROLE_RISK_MANAGER(3),
        ROLE_RISK_STAFF(4),
        ROLE_OPERATION_MANAGER(3),
        ROLE_OPERATION_STAFF(4),
        ROLE_SALES_MANAGER(3),
        ROLE_SALES_STAFF(4);

        private final int priority;

        RoleName(int priority) {
            this.priority = priority;
        }
    }
}
