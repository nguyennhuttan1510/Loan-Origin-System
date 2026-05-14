package com.example.Loan.loan.dto;

import com.example.Loan.loan.model.Application;
import com.example.Loan.product.models.LoanProduct;
import com.example.Loan.user.model.User;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class UpdateApplication {
    private Application.ApplicationStatus status;
    private User assignedTo;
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
    private User reviewedBy;
    private LocalDateTime reviewedAt;
    private String reviewerNotes;
    private String internalNotes;
    private LocalDateTime submittedAt;
    private LocalDateTime expiresAt;
}
