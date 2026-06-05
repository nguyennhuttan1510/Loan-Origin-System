package com.example.Loan.loan.dto;

import com.example.Loan.loan.model.Application;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class UnderwritingDetailResponse {

    // ── Basic info ─────────────────────────────────────────────────────────────
    private Long id;
    private String applicationNumber;
    private Application.ApplicationStatus status;
    private Application.ApplicationChannel channel;
    private LocalDateTime submittedAt;
    private LocalDateTime createdAt;
    private UUID borrowerId;
    private UUID assignedTo;

    // ── Loan info ──────────────────────────────────────────────────────────────
    private BigDecimal requestedAmount;
    private Integer requestedTenureMonths;
    private String purpose;
    private String purposeDetails;

    // ── Employment info ────────────────────────────────────────────────────────
    private Application.EmploymentType employmentType;
    private String employerName;
    private String industry;
    private String jobTitle;
    private Integer employmentDurationMonths;
    private Application.ContractType contractType;

    // ── Financial info ─────────────────────────────────────────────────────────
    private BigDecimal monthlyIncome;
    private BigDecimal otherIncome;
    private BigDecimal totalMonthlyIncome;
    private BigDecimal monthlyExpenses;
    private BigDecimal existingDebts;
    private BigDecimal monthlyDebtPayments;
    private BigDecimal dtiRatio;

    // ── Assets info ────────────────────────────────────────────────────────────
    private BigDecimal totalAssets;
    private Boolean hasCollateral;
    private String collateralDescription;
    private BigDecimal estimatedCollateralValue;

    // ── CIC info ───────────────────────────────────────────────────────────────
    private Integer cicScore;
    private Integer creditHistoryYears;
    private Integer totalLoansCount;
    private Integer activeLoansCount;
    private Integer latePaymentCount;
    private Integer maxDaysLate;
    private Boolean hasDefaultHistory;
    private BigDecimal onTimePaymentPercentage;
    private BigDecimal creditUtilizationRatio;
    private Integer inquiriesLast6Months;

    // ── Auto Score ─────────────────────────────────────────────────────────────
    private Integer autoScoreTotal;
    private String autoScoreGrade;
    private BigDecimal autoScoreCredit;
    private BigDecimal autoScoreIncome;
    private BigDecimal autoScoreEmployment;
    private BigDecimal autoScoreCreditHistory;
    private BigDecimal autoScoreCollateral;

    // ── Risk Score ─────────────────────────────────────────────────────────────
    private Integer riskScoreTotal;
    private Application.RiskRating riskRating;
    private BigDecimal riskScorePd;
    private BigDecimal riskScoreLgd;
    private BigDecimal riskScoreEad;
    private BigDecimal probabilityOfDefaultPct;
    private BigDecimal expectedCreditLoss;

    // ── Recommendation ─────────────────────────────────────────────────────────
    private BigDecimal recommendedAmount;
    private BigDecimal recommendedInterestRate;
    private Integer recommendedTenureMonths;
    private BigDecimal recommendedEmi;
    private BigDecimal totalInterest;
    private BigDecimal totalRepaymentAmount;

    // ── Decision ───────────────────────────────────────────────────────────────
    private Application.DecisionStatus underwritingDecision;
    private String decisionReason;
    private String conditionsRequired;

    // ── Review audit trail ─────────────────────────────────────────────────────
    private UUID reviewedBy;
    private LocalDateTime reviewedAt;
    private String reviewerNotes;
    private String rejectionReason;
}
