package com.example.Loan.authentication.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthenticationResponse {
    public String accessToken;
}
