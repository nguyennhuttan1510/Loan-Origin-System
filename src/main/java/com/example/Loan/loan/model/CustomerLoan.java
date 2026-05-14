package com.example.Loan.loan.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * JPA Entity for Underwriting Calculation Parameters
 * Maps to table: underwriting_calculation_params
 *
 * Stores all necessary data for calculating:
 * - Auto Score (0-1000)
 * - Risk Score (0-100)
 * - Underwriting Decision
 * - Loan Recommendations
 */
@Entity
@Table(name = "underwriting_calculation_params", indexes = {
        @Index(name = "idx_application", columnList = "application_id"),
        @Index(name = "idx_borrower", columnList = "borrower_id"),
        @Index(name = "idx_auto_score", columnList = "auto_score_total"),
        @Index(name = "idx_risk_score", columnList = "risk_score_total"),
        @Index(name = "idx_decision", columnList = "underwriting_decision"),
        @Index(name = "idx_assessment_date", columnList = "assessment_date")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerLoan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ==================== REFERENCE IDs ====================

    @Column(name = "application_id", nullable = false)
    private Long applicationId;

    @Column(name = "borrower_id", nullable = false)
    private Long borrowerId;

    // ==================== LOAN REQUEST INFO ====================

    @Column(name = "requested_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedAmount;

    @Column(name = "requested_tenure_months", nullable = false)
    private Integer requestedTenureMonths;

    @Column(name = "loan_purpose", length = 100)
    private String loanPurpose;

    // ==================== PERSONAL INFO ====================

    @Column(name = "age", nullable = false)
    private Integer age;

    @Column(name = "gender", length = 10)
    private String gender;

    @Column(name = "marital_status", length = 20)
    private String maritalStatus;

    @Column(name = "number_of_dependents")
    @Builder.Default
    private Integer numberOfDependents = 0;

    @Column(name = "education_level", length = 50)
    private String educationLevel;

    // ==================== INCOME INFO ====================

    @Column(name = "monthly_income", nullable = false, precision = 15, scale = 2)
    private BigDecimal monthlyIncome;

    @Column(name = "other_income", precision = 15, scale = 2)
    @Builder.Default
    private BigDecimal otherIncome = BigDecimal.ZERO;

    @Column(name = "total_monthly_income", precision = 15, scale = 2)
    private BigDecimal totalMonthlyIncome;

    @Column(name = "income_source", length = 50)
    private String incomeSource;

    @Column(name = "income_trend", length = 20)
    private String incomeTrend;

    @Column(name = "income_stability_months")
    private Integer incomeStabilityMonths;

    // ==================== EXPENSES & DEBT INFO ====================

    @Column(name = "monthly_expenses", precision = 15, scale = 2)
    @Builder.Default
    private BigDecimal monthlyExpenses = BigDecimal.ZERO;

    @Column(name = "monthly_debt_payments", precision = 15, scale = 2)
    @Builder.Default
    private BigDecimal monthlyDebtPayments = BigDecimal.ZERO;

    @Column(name = "existing_debts", precision = 15, scale = 2)
    @Builder.Default
    private BigDecimal existingDebts = BigDecimal.ZERO;

    @Column(name = "dti_ratio", precision = 5, scale = 2)
    private BigDecimal dtiRatio;

    // ==================== EMPLOYMENT INFO ====================

    @Column(name = "employment_type", length = 30)
    private String employmentType;

    @Column(name = "employer_name", length = 200)
    private String employerName;

    @Column(name = "employer_type", length = 50)
    private String employerType;

    @Column(name = "job_title", length = 100)
    private String jobTitle;

    @Column(name = "industry", length = 100)
    private String industry;

    @Column(name = "employment_duration_months")
    private Integer employmentDurationMonths;

    @Column(name = "employment_contract_type", length = 30)
    private String employmentContractType;

    // ==================== CREDIT BUREAU DATA (CIC) ====================

    @Column(name = "cic_score")
    private Integer cicScore;

    @Column(name = "credit_history_years")
    private Integer creditHistoryYears;

    @Column(name = "total_loans_count")
    @Builder.Default
    private Integer totalLoansCount = 0;

    @Column(name = "closed_loans_count")
    @Builder.Default
    private Integer closedLoansCount = 0;

    @Column(name = "active_loans_count")
    @Builder.Default
    private Integer activeLoansCount = 0;

    @Column(name = "late_payment_count")
    @Builder.Default
    private Integer latePaymentCount = 0;

    @Column(name = "max_days_late")
    @Builder.Default
    private Integer maxDaysLate = 0;

    @Column(name = "has_default_history")
    @Builder.Default
    private Boolean hasDefaultHistory = false;

    @Column(name = "on_time_payment_percentage", precision = 5, scale = 2)
    @Builder.Default
    private BigDecimal onTimePaymentPercentage = new BigDecimal("100.00");

    @Column(name = "total_credit_limit", precision = 15, scale = 2)
    private BigDecimal totalCreditLimit;

    @Column(name = "total_debt_outstanding", precision = 15, scale = 2)
    private BigDecimal totalDebtOutstanding;

    @Column(name = "credit_utilization_ratio", precision = 5, scale = 2)
    private BigDecimal creditUtilizationRatio;

    @Column(name = "inquiries_last_6_months")
    @Builder.Default
    private Integer inquiriesLast6Months = 0;

    // ==================== COLLATERAL INFO ====================

    @Column(name = "has_collateral")
    @Builder.Default
    private Boolean hasCollateral = false;

    @Column(name = "collateral_type", length = 50)
    private String collateralType;

    @Column(name = "collateral_description", length = 500)
    private String collateralDescription;

    @Column(name = "estimated_collateral_value", precision = 15, scale = 2)
    private BigDecimal estimatedCollateralValue;

    @Column(name = "appraised_collateral_value", precision = 15, scale = 2)
    private BigDecimal appraisedCollateralValue;

    @Column(name = "ltv_ratio", precision = 5, scale = 2)
    private BigDecimal ltvRatio;

    @Column(name = "collateral_liquidity", length = 20)
    private String collateralLiquidity;

    // ==================== GUARANTOR INFO ====================

    @Column(name = "has_guarantor")
    @Builder.Default
    private Boolean hasGuarantor = false;

    @Column(name = "number_of_guarantors")
    @Builder.Default
    private Integer numberOfGuarantors = 0;

    @Column(name = "guarantor_relationship", length = 50)
    private String guarantorRelationship;

    // ==================== BANKING RELATIONSHIP ====================

    @Column(name = "is_existing_customer")
    @Builder.Default
    private Boolean isExistingCustomer = false;

    @Column(name = "customer_since_date")
    private LocalDate customerSinceDate;

    @Column(name = "has_salary_account")
    @Builder.Default
    private Boolean hasSalaryAccount = false;

    @Column(name = "has_savings_account")
    @Builder.Default
    private Boolean hasSavingsAccount = false;

    @Column(name = "average_monthly_balance", precision = 15, scale = 2)
    private BigDecimal averageMonthlyBalance;

    @Column(name = "previous_loans_with_bank")
    @Builder.Default
    private Integer previousLoansWithBank = 0;

    @Column(name = "previous_loan_performance", length = 20)
    private String previousLoanPerformance;

    // ==================== RISK INDICATORS ====================

    @Column(name = "blacklist_status")
    @Builder.Default
    private Boolean blacklistStatus = false;

    @Column(name = "fraud_alert")
    @Builder.Default
    private Boolean fraudAlert = false;

    @Column(name = "pep_status")
    @Builder.Default
    private Boolean pepStatus = false;

    @Column(name = "behavior_score")
    private Integer behaviorScore;

    @Column(name = "repayment_capacity_score")
    private Integer repaymentCapacityScore;

    // ==================== CALCULATED SCORES - AUTO SCORE ====================

    @Column(name = "auto_score_credit", precision = 5, scale = 2)
    private BigDecimal autoScoreCredit;

    @Column(name = "auto_score_income", precision = 5, scale = 2)
    private BigDecimal autoScoreIncome;

    @Column(name = "auto_score_employment", precision = 5, scale = 2)
    private BigDecimal autoScoreEmployment;

    @Column(name = "auto_score_credit_history", precision = 5, scale = 2)
    private BigDecimal autoScoreCreditHistory;

    @Column(name = "auto_score_collateral", precision = 5, scale = 2)
    private BigDecimal autoScoreCollateral;

    @Column(name = "auto_score_total")
    private Integer autoScoreTotal;

    @Column(name = "auto_score_grade", length = 5)
    private String autoScoreGrade;

    // ==================== CALCULATED SCORES - RISK SCORE ====================

    @Column(name = "risk_score_pd", precision = 5, scale = 2)
    private BigDecimal riskScorePd;

    @Column(name = "risk_score_lgd", precision = 5, scale = 2)
    private BigDecimal riskScoreLgd;

    @Column(name = "risk_score_ead", precision = 5, scale = 2)
    private BigDecimal riskScoreEad;

    @Column(name = "risk_score_total")
    private Integer riskScoreTotal;

    @Column(name = "risk_rating", length = 20)
    private String riskRating;

    @Column(name = "expected_credit_loss", precision = 15, scale = 2)
    private BigDecimal expectedCreditLoss;

    @Column(name = "probability_of_default_pct", precision = 5, scale = 2)
    private BigDecimal probabilityOfDefaultPct;

    // ==================== RECOMMENDATIONS ====================

    @Column(name = "recommended_amount", precision = 15, scale = 2)
    private BigDecimal recommendedAmount;

    @Column(name = "recommended_interest_rate", precision = 5, scale = 2)
    private BigDecimal recommendedInterestRate;

    @Column(name = "recommended_tenure_months")
    private Integer recommendedTenureMonths;

    @Column(name = "recommended_emi", precision = 15, scale = 2)
    private BigDecimal recommendedEmi;

    @Column(name = "total_interest", precision = 15, scale = 2)
    private BigDecimal totalInterest;

    @Column(name = "total_repayment_amount", precision = 15, scale = 2)
    private BigDecimal totalRepaymentAmount;

    @Column(name = "projected_dti_ratio", precision = 5, scale = 2)
    private BigDecimal projectedDtiRatio;

    // ==================== DECISION ====================

    @Column(name = "underwriting_decision", length = 20)
    private String underwritingDecision;

    @Column(name = "decision_reason", columnDefinition = "TEXT")
    private String decisionReason;

    @Column(name = "conditions_required", columnDefinition = "TEXT")
    private String conditionsRequired;

    // ==================== METADATA ====================

    @Column(name = "assessment_date")
    private LocalDateTime assessmentDate;

    @Column(name = "assessed_by")
    private Long assessedBy;

    @Column(name = "data_source", length = 50)
    private String dataSource;

    @Column(name = "data_quality_score")
    private Integer dataQualityScore;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // ==================== HELPER METHODS ====================

    /**
     * Calculate DTI Ratio
     */
    public void calculateDtiRatio() {
        if (monthlyIncome != null && monthlyIncome.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal debt = monthlyDebtPayments != null ? monthlyDebtPayments : BigDecimal.ZERO;
            this.dtiRatio = debt.divide(monthlyIncome, 4, BigDecimal.ROUND_HALF_UP)
                    .multiply(new BigDecimal("100"))
                    .setScale(2, BigDecimal.ROUND_HALF_UP);
        }
    }

    /**
     * Calculate LTV Ratio
     */
    public double calculateLtvRatio() {
        BigDecimal result;
        if (Boolean.TRUE.equals(hasCollateral) && estimatedCollateralValue != null &&
                estimatedCollateralValue.compareTo(BigDecimal.ZERO) > 0) {
            result = requestedAmount.divide(estimatedCollateralValue, 4, RoundingMode.HALF_UP)
                    .multiply(new BigDecimal("100"))
                    .setScale(2, RoundingMode.HALF_UP);

        } else {
            result = new BigDecimal("100.00");
        }
        this.ltvRatio = result;
        return result.doubleValue();
    }

    /**
     * Calculate annual income
     */
    public BigDecimal calculateAnnualIncome() {
        return totalMonthlyIncome.multiply(new BigDecimal(12));
    }

    /**
     * Calculate Total Monthly Income
     */
    public void calculateTotalMonthlyIncome() {
        BigDecimal other = otherIncome != null ? otherIncome : BigDecimal.ZERO;
        this.totalMonthlyIncome = monthlyIncome.add(other);
    }

    /**
     * Check if auto score is calculated
     */
    public boolean isAutoScoreCalculated() {
        return autoScoreTotal != null && autoScoreTotal > 0;
    }

    /**
     * Check if risk score is calculated
     */
    public boolean isRiskScoreCalculated() {
        return riskScoreTotal != null && riskScoreTotal >= 0;
    }

    /**
     * Check if decision is made
     */
    public boolean isDecisionMade() {
        return underwritingDecision != null && !underwritingDecision.isEmpty();
    }

    /**
     * Check if recommendations are available
     */
    public boolean hasRecommendations() {
        return recommendedAmount != null && recommendedInterestRate != null;
    }

    /**
     * Get decision status
     */
    public DecisionStatus getDecisionStatus() {
        if (!isDecisionMade()) return DecisionStatus.PENDING;

        switch (underwritingDecision) {
            case "APPROVE":
                return DecisionStatus.APPROVED;
            case "MANUAL_REVIEW":
                return DecisionStatus.MANUAL_REVIEW;
            case "REJECT":
                return DecisionStatus.REJECTED;
            default:
                return DecisionStatus.PENDING;
        }
    }

    /**
     * Get auto score classification
     */
    public AutoScoreClassification getAutoScoreClassification() {
        if (autoScoreTotal == null) return AutoScoreClassification.NOT_CALCULATED;

        if (autoScoreTotal >= 900) return AutoScoreClassification.EXCELLENT;
        if (autoScoreTotal >= 800) return AutoScoreClassification.VERY_GOOD;
        if (autoScoreTotal >= 700) return AutoScoreClassification.GOOD;
        if (autoScoreTotal >= 600) return AutoScoreClassification.FAIR;
        if (autoScoreTotal >= 500) return AutoScoreClassification.POOR;
        return AutoScoreClassification.VERY_POOR;
    }

    /**
     * Get risk classification
     */
    public RiskClassification getRiskClassification() {
        if (riskScoreTotal == null) return RiskClassification.NOT_CALCULATED;

        if (riskScoreTotal <= 20) return RiskClassification.VERY_LOW;
        if (riskScoreTotal <= 35) return RiskClassification.LOW;
        if (riskScoreTotal <= 50) return RiskClassification.MEDIUM;
        if (riskScoreTotal <= 65) return RiskClassification.HIGH;
        return RiskClassification.VERY_HIGH;
    }

    // ==================== ENUMS ====================

    public enum DecisionStatus {
        PENDING,
        APPROVED,
        MANUAL_REVIEW,
        REJECTED
    }

    public enum AutoScoreClassification {
        NOT_CALCULATED,
        VERY_POOR,
        POOR,
        FAIR,
        GOOD,
        VERY_GOOD,
        EXCELLENT
    }

    public enum RiskClassification {
        NOT_CALCULATED,
        VERY_LOW,
        LOW,
        MEDIUM,
        HIGH,
        VERY_HIGH
    }
}