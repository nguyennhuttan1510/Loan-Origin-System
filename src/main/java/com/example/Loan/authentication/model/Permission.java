package com.example.Loan.authentication.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "permissions")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, unique = true)
    private String name;

    @Column(length = 50)
    private String resource;

    @Column(length = 50)
    private String action;
}
