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
    // form fields — customerInfo
    private String dateOfBirth;
    private String nationalId;
    private String nationalIdIssueDate;
    private String nationalIdIssuePlace;
    private String email;
    private String phone;
    private String bidvRelationship;
    // form fields — customerIncome
    private String employerAddress;
    private String employerPhone;
    private String businessIncome;
    private String rentalIncome;
    private String incomeSource;
    private String livingExpenses;
    private String realEstateAssets;
    private String movableAssets;
    private String depositAssets;
    // form fields — customerRelationship
    private String referenceName1;
    private String referencePhone1;
    private String referenceRelation1;
    private String referenceAddress1;
    private String existingCustomer;
    private String accountNumber;
    // form fields — customerInfo bổ sung
    private String landlinePhone;
    // form fields — customerRelationship bổ sung
    private String referenceName2;
    private String referencePhone2;
    private String referenceRelation2;
    // form fields — coborrower
    private String coborrowerName;
    private String coborrowerDateOfBirth;
    private String coborrowerGender;
    private String coborrowerIdNumber;
    private String coborrowerIdIssueDate;
    private String coborrowerIdIssuePlace;
    private String coborrowerCurrentAddress;
    private String coborrowerMobilePhone;
    private String coborrowerMonthlyIncome;
    // form fields — loanInfo bổ sung
    private String repaymentAccountNumber;
    // form fields — customerLocation
    private String permanentAddress;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    private String residenceType;
    private String yearsAtAddress;
    // form fields — loanInfo
    private String loanType;
    private String loanMethod;
    private String repaymentSource;
    private String principalRepaymentPeriod;
    private String interestRepaymentPeriod;
    private String principalRepaymentMethod;
    private String repaymentMethod;
    private String collateralType;
    private String collateralValue;
    private String collateralAddress;
    private String collateralOwnerType;
    private String insurancePackage;
    private String insurancePaymentMethod;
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
