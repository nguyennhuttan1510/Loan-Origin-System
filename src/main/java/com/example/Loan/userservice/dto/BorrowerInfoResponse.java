package com.example.Loan.userservice.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BorrowerInfoResponse {
    private String userCode;
    private String username;
    private String email;
    private String fullName;
    private String phoneNumber;
    private String nationalId;
    private String national;
    private String userType;
    private boolean active;
}
