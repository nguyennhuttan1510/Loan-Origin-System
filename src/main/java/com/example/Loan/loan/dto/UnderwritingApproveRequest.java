package com.example.Loan.loan.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UnderwritingApproveRequest {
    @NotBlank(message = "reviewerNotes is required")
    private String reviewerNotes;
}
