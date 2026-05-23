package com.example.Loan.userservice.dto;

import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class GetOrRegisterRequest {
    String phoneNumber;
    String nationalId;
    String fullName;
    String national;
}
