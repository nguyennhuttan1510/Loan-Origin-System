package com.example.Loan.seeder.model;

// ─────────────────────────────────────────────────────────────────────────
// Seed DTO — Jackson serializes via @Getter; null fields skipped by NON_NULL
// ─────────────────────────────────────────────────────────────────────────

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LoanApplicationSeed {
    // identity
    private String applicationNumber;
    // borrower
    private String borrowerId;
    private String borrowerName;
    private int    age;
    private String gender;
    private String maritalStatus;
    // loan request
    private String loanProductCode;
    private long   requestedAmount;
    private int    requestedTenureMonths;
    private String purpose;
    private String channel;
    // employment
    private String employmentType;
    private String employerName;
    private String industry;
    private String jobTitle;
    private int    employmentDurationMonths;
    private String contractType;            // nullable
    // financials
    private long   monthlyIncome;
    private long   otherIncome;
    private long   totalMonthlyIncome;
    private long   monthlyDebtPayments;
    private double dtiRatio;
    // credit bureau (CIC)
    private int     cicScore;
    private int     creditHistoryYears;
    private int     closedLoansCount;
    private int     activeLoansCount;
    private int     latePaymentCount;
    private int     maxDaysLate;
    private boolean hasDefaultHistory;
    private double  onTimePaymentPercentage;
    private long    totalCreditLimit;
    private long    totalDebtOutstanding;
    private double  creditUtilizationRatio;
    private int     inquiriesLast6Months;
    // collateral
    private boolean hasCollateral;
    private String  collateralDescription;   // nullable
    private long    estimatedCollateralValue;
    private boolean hasGuarantor;
    private int     numberOfGuarantors;
    // scores
    private int    autoScoreTotal;
    private String autoScoreGrade;
    private int    riskScoreTotal;
    private String riskRating;
    // decision
    private String status;
    private String underwritingDecision;
    private String decisionReason;
    // timestamps (ISO-8601 string)
    private String submittedAt;
    private String reviewedAt;               // nullable
}
