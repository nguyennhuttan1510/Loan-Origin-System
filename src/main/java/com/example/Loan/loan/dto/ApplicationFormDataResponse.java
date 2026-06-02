package com.example.Loan.loan.dto;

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
    // identity
    private String applicationNumber;
    // borrower (Application entity does not store name; always empty string)
    private String borrowerName;
    private Integer age;
    private String gender;
    private String maritalStatus;
    // loan request
    private String loanProductCode;
    private Long requestedAmount;
    private Integer requestedTenureMonths;
    private String purpose;
    private String channel;
    // employment
    private String employmentType;
    private String employerName;
    private String industry;
    private String jobTitle;
    private Integer employmentDurationMonths;
    private String contractType;
    // customerIncome form fields available in entity
    private String employerAddress;
    private String incomeSource;    // maps from otherIncomeSource
    private String livingExpenses;  // maps from monthlyExpenses (as String)
    // customerLocation form fields available in entity
    private String permanentAddress;
    private String addressLine1;    // maps from currentAddress
    private String residenceType;
    private String yearsAtAddress;  // computed from residenceDurationMonths / 12
    // financials
    private Long monthlyIncome;
    private Long otherIncome;
    private Long totalMonthlyIncome;
    private Long monthlyDebtPayments;
    private Double dtiRatio;
    // CIC / credit bureau
    private Integer cicScore;
    private Integer creditHistoryYears;
    private Integer closedLoansCount;
    private Integer activeLoansCount;
    private Integer latePaymentCount;
    private Integer maxDaysLate;
    private Boolean hasDefaultHistory;
    private Double onTimePaymentPercentage;
    private Long totalCreditLimit;
    private Long totalDebtOutstanding;
    private Double creditUtilizationRatio;
    private Integer inquiriesLast6Months;
    // collateral
    private Boolean hasCollateral;
    private String collateralDescription;
    private Long estimatedCollateralValue;
    private Boolean hasGuarantor;
    private Integer numberOfGuarantors;
    // loanInfo form fields available in entity
    private String repaymentMethod;  // maps from requestedRepaymentFrequency
    // scores
    private Integer autoScoreTotal;
    private String autoScoreGrade;
    private Integer riskScoreTotal;
    private String riskRating;
    // decision
    private String status;
    private String underwritingDecision;
    private String decisionReason;
    // timestamps (ISO-8601 string)
    private String submittedAt;
    private String reviewedAt;
}
