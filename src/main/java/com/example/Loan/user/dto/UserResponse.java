package com.example.Loan.user.dto;

import com.example.Loan.user.model.User;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {
    private Long id;
    private String username;
    private String phoneNumber;
    private String nationalId;
    private String fullName;
    private String type;
}
