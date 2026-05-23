package com.example.Loan.loan.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateLoanRequest {
    private Long loanApplicationId;
}
