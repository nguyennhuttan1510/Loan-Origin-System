package com.example.Loan.userservice.dto;

import lombok.*;
import java.util.Set;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor
public class UserSummaryResponse {
    UUID id;
    String username;
    String userType;
    Set<String> roles;
    boolean active;
}
