package com.example.Loan.loan.dto;

import com.example.Loan.loan.model.Application;
import com.example.Loan.product.models.LoanProduct;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class UpdateApplication {
    private Application.ApplicationStatus status;
    private UUID assignedTo;
    private LocalDateTime assignedAt;
    private Integer autoScore;
    private String autoScoreResult;
    private Integer riskScore;
    private Application.RiskRating riskRating;
    private BigDecimal recommendedAmount;
    private BigDecimal recommendedInterestRate;
    private Integer recommendedTenureMonths;
    private LoanProduct.RepaymentFrequency requestedRepaymentFrequency;
    private String rejectionReason;
    private UUID reviewedBy;
    private LocalDateTime reviewedAt;
    private String reviewerNotes;
    private String internalNotes;
    private LocalDateTime submittedAt;
    private LocalDateTime expiresAt;
}
