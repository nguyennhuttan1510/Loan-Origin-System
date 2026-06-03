package com.example.Loan.loan.dto;

import com.example.Loan.userservice.dto.BorrowerInfoResponse;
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
public class ApplicationFormDataResponse {

    // ── identity ────────────────────────────────────────────────────────────────
    private Long id;
    private String applicationNumber;
    private String borrowerId;

    // ── borrower (fetched from user-service) ────────────────────────────────────
    private BorrowerInfoResponse borrower;
    /** @deprecated borrowerName is always empty in the entity; use borrower.fullName */
    private String borrowerName;

    // ── personal info ───────────────────────────────────────────────────────────
    private Integer age;
    private String gender;
    private String maritalStatus;
    private Integer numberOfDependents;
    private String educationLevel;

    // ── loan request ─────────────────────────────────────────────────────────────
    private Long   loanProductId;
    private String loanProductCode;
    private String loanProductName;
    private Long   requestedAmount;
    private Integer requestedTenureMonths;
    private String purpose;
    private String purposeDetails;
    private String channel;

    // ── employment ───────────────────────────────────────────────────────────────
    private String employmentType;
    private String employerName;
    private String industry;
    private String jobTitle;
    private Integer employmentDurationMonths;
    private String employmentStartDate;       // LocalDate → ISO string (yyyy-MM-dd)
    private String contractType;
    private String employerAddress;

    // ── income ───────────────────────────────────────────────────────────────────
    private String incomeSource;              // maps from otherIncomeSource
    private Long   monthlyExpenses;           // raw value (BigDecimal → Long)
    private String livingExpenses;            // same value as String (legacy mapping)
    private String expensesBreakdown;
    private Long   existingDebts;
    private String debtsDetails;

    // ── location ─────────────────────────────────────────────────────────────────
    private String permanentAddress;
    private String addressLine1;              // maps from currentAddress
    private String residenceType;
    private Integer residenceDurationMonths;  // raw value in months
    private String yearsAtAddress;            // computed: residenceDurationMonths / 12

    // ── emergency contact ────────────────────────────────────────────────────────
    private String emergencyContactPhone;
    private String emergencyContactName;
    private String emergencyContactRelationship;

    // ── assets ───────────────────────────────────────────────────────────────────
    private Long   totalAssets;
    private String assetsDetails;
    private Boolean hasCollateral;
    private String collateralDescription;
    private Long   estimatedCollateralValue;
    private Boolean hasGuarantor;
    private Integer numberOfGuarantors;

    // ── financials ───────────────────────────────────────────────────────────────
    private Long   monthlyIncome;
    private Long   otherIncome;
    private Long   totalMonthlyIncome;
    private Long   monthlyDebtPayments;
    private Double dtiRatio;

    // ── CIC / credit bureau ──────────────────────────────────────────────────────
    private Integer cicScore;
    private Integer creditHistoryYears;
    private Integer totalLoansCount;
    private Integer closedLoansCount;
    private Integer activeLoansCount;
    private Integer latePaymentCount;
    private Integer maxDaysLate;
    private Boolean hasDefaultHistory;
    private Double  onTimePaymentPercentage;
    private Long    totalCreditLimit;
    private Long    totalDebtOutstanding;
    private Double  creditUtilizationRatio;
    private Integer inquiriesLast6Months;

    // ── repayment ────────────────────────────────────────────────────────────────
    private String repaymentMethod;           // maps from requestedRepaymentFrequency

    // ── auto score ───────────────────────────────────────────────────────────────
    private Double  autoScoreCredit;
    private Double  autoScoreIncome;
    private Double  autoScoreEmployment;
    private Double  autoScoreCreditHistory;
    private Double  autoScoreCollateral;
    private Integer autoScoreTotal;
    private String  autoScoreGrade;

    // ── risk score ───────────────────────────────────────────────────────────────
    private Double  riskScorePd;
    private Double  riskScoreLgd;
    private Double  riskScoreEad;
    private Integer riskScoreTotal;
    private String  riskRating;
    private Long    expectedCreditLoss;
    private Double  probabilityOfDefaultPct;

    // ── recommendations ──────────────────────────────────────────────────────────
    private Long    recommendedAmount;
    private Double  recommendedInterestRate;
    private Integer recommendedTenureMonths;
    private Long    recommendedEmi;
    private Long    totalInterest;
    private Long    totalRepaymentAmount;
    private Double  projectedDtiRatio;

    // ── decision ─────────────────────────────────────────────────────────────────
    private String status;
    private String underwritingDecision;
    private String decisionReason;
    private String conditionsRequired;
    private String rejectionReason;

    // ── review ───────────────────────────────────────────────────────────────────
    private String assignedTo;               // UUID → String
    private String assignedAt;               // ISO-8601
    private String reviewedBy;               // UUID → String
    private String reviewerNotes;
    private String internalNotes;

    // ── tracking ─────────────────────────────────────────────────────────────────
    private String createdBy;               // UUID → String
    private String applicationSource;
    private String referralCode;

    // ── timestamps ───────────────────────────────────────────────────────────────
    private String submittedAt;             // ISO-8601
    private String reviewedAt;             // ISO-8601
    private String expiresAt;              // ISO-8601
    private String createdAt;              // ISO-8601
    private String updatedAt;              // ISO-8601
}
