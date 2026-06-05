package com.example.Loan.loan.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UnderwritingRejectRequest {
    @NotBlank(message = "rejectionReason is required")
    private String rejectionReason;
    private String reviewerNotes;
}
