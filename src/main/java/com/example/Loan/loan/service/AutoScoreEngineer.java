package com.example.Loan.loan.service;

import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.model.CustomerLoan;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class AutoScoreEngineer {

    /*
    * AUTO SCORE = (CS × 0.35) + (IS × 0.25) + (ES × 0.20) + (CH × 0.15) + (CC × 0.05)

    Where:
    - CS = Credit Score (0-100)
    - IS = Income Stability Score (0-100)
    - ES = Employment Stability Score (0-100)
    - CH = Credit History Score (0-100)
    - CC = Collateral Coverage Score (0-100)

    Final AUTO SCORE = (Sum × 10) → Range: 0-1000
    * */

    public static AutoScoreResult calculateAutoScore(Application application) {
        AutoScoreResult result = new AutoScoreResult();

        // Component 1: Credit Score (35%)
        double creditScore = calculateCreditScore(application);
        result.setCreditScore(creditScore);

        // Component 2: Income Stability Score (25%)
        double incomeScore = calculateIncomeStabilityScore(application);
        result.setIncomeStabilityScore(incomeScore);

        // Component 3: Employment Stability Score (20%)
        double employmentScore = calculateEmploymentStabilityScore(application);
        result.setEmploymentStabilityScore(employmentScore);

        // Component 4: Credit History Score (15%)
        double creditHistoryScore = calculateCreditHistoryScore(application);
        result.setCreditHistoryScore(creditHistoryScore);

        // Component 5: Collateral Coverage Score (5%)
        double collateralScore = calculateCollateralCoverageScore(application);
        result.setCollateralCoverageScore(collateralScore);

        // Calculate weighted total
        double weightedSum = (creditScore * 0.35) +
                (incomeScore * 0.25) +
                (employmentScore * 0.20) +
                (creditHistoryScore * 0.15) +
                (collateralScore * 0.05);

        // Scale to 0-1000
        int totalScore = (int) Math.round(weightedSum * 10);
        result.setTotalScore(totalScore);

        // Determine grade
        result.setGrade(determineAutoScoreGrade(totalScore));

        // DTI
        result.setDti(calculateDTI(application));

        // EMI
        result.setEmi(calculateEMI(
                application.getRequestedAmount(),
                application.getTotalInterest(),
                application.getRequestedTenureMonths()));

        return result;
    }





    /*
     * Calculate Credit Score (0-100)
     * Components: CIC Score, Payment History, Credit Utilization, Account Age
     *
     * CS = (CIC_Normalized × 0.5) + (Payment_History × 0.3) +
     * (Credit_Util × 0.15) + (Account_Age × 0.05)
     * */
    private static double calculateCreditScore(Application application) {
        double normalizedCICScore = normalizeCICScore(application.getCicScore());
        double paymentHistoryScore = calculatePaymentHistoryScore(application);
        double creditUtilizationScore = calculateCreditUtilizationScore(application);
        double accountAgeScore = calculateAccountAgeScore(application);
        return (normalizedCICScore * 0.5) +
                (paymentHistoryScore * 0.3) +
                (creditUtilizationScore * 0.15) +
                (accountAgeScore * 0.05);
    }

    private static double calculatePaymentHistoryScore(Application application) {
        int latePayments = application.getLatePaymentCount();
        int severeLateDays = application.getMaxDaysLate();

        if (Boolean.TRUE.equals(application.getHasDefaultHistory())) return 0.0;
        if (severeLateDays > 30) return 30.0;
        if (latePayments >= 6) return 30.0;
        if (latePayments >= 3) return 60.0;
        if (latePayments >= 1 && severeLateDays < 30) return 80.0;
        return 100.0;
    }

    private static double normalizeCICScore(Integer cicScore) {
        if (cicScore == null) return 50.0; // New customer

        if (cicScore >= 750) return 100.0;
        if (cicScore >= 700) return 85.0;
        if (cicScore >= 650) return 70.0;
        if (cicScore >= 600) return 55.0;
        if (cicScore >= 550) return 40.0;
        return 20.0;
    }

    private static double calculateCreditUtilizationScore(Application application) {
        if (application.getTotalCreditLimit() == null ||
                application.getTotalCreditLimit().compareTo(BigDecimal.ZERO) == 0) {
            return 50.0; // No credit history
        }

        BigDecimal utilization = application.getTotalDebtOutstanding()
                .divide(application.getTotalCreditLimit(), 4, RoundingMode.HALF_UP)
                .multiply(new BigDecimal("100"));

        double utilizationPct = utilization.doubleValue();

        if (utilizationPct < 30) return 100.0;
        if (utilizationPct < 50) return 80.0;
        if (utilizationPct < 70) return 60.0;
        if (utilizationPct < 90) return 40.0;
        return 20.0;
    }

    private static double calculateAccountAgeScore(Application application) {
        if (application.getCreditHistoryYears() == null) return 20.0;

        int years = application.getCreditHistoryYears();

        if (years >= 10) return 100.0;
        if (years >= 7) return 80.0;
        if (years >= 5) return 60.0;
        if (years >= 3) return 40.0;
        return 20.0;
    }


    /**
     * Calculate Income Stability Score (0-100)
     * Components: Income Level, DTI, Income Source, Income Trend

     * IS = (Income_Level × 0.4) + (DTI_Score × 0.35) +
     *      (Income_Source × 0.15) + (Income_Trend × 0.1)
     */
    private static double calculateIncomeStabilityScore(Application application) {
        // 1. Income Level (40%)
        double incomeLevel = calculateIncomeLevelScore(application);

        // 2. DTI Score (35%)
        double dtiScore = calculateDTIScore(application);

        // 3. Income Source (15%)
        double incomeSource = calculateIncomeSourceScore(application);

        // 4. Income Trend (10%)
        double incomeTrend = calculateIncomeTrendScore(application);

        return (incomeLevel * 0.4) +
                (dtiScore * 0.35) +
                (incomeSource * 0.15) +
                (incomeTrend * 0.1);
    }


    private static double calculateIncomeLevelScore(Application application) {
        // Calculate EMI
        BigDecimal emi = calculateEMI(
                application.getRequestedAmount(),
                application.getTotalInterest(),
                application.getRequestedTenureMonths()
        );

        // Income to EMI ratio
        if(emi.compareTo(BigDecimal.ZERO) == 0) {
            return 0;
        }

        BigDecimal ratio = application.getMonthlyIncome()
                .divide(emi, 2, RoundingMode.HALF_UP);

        double ratioValue = ratio.doubleValue();

        if (ratioValue >= 5.0) return 100.0;
        if (ratioValue >= 4.0) return 85.0;
        if (ratioValue >= 3.0) return 70.0;
        if (ratioValue >= 2.0) return 50.0;
        return 20.0;
    }

    private static double calculateDTIScore(Application application) {
        BigDecimal dti = calculateDTI(application);
        double dtiPct = dti.doubleValue();

        if (dtiPct <= 20) return 100.0;
        if (dtiPct <= 30) return 85.0;
        if (dtiPct <= 40) return 70.0;
        if (dtiPct <= 50) return 50.0;
        return 20.0;
    }

    private static double calculateIncomeSourceScore(Application application) {
        Application.EmploymentType empType = application.getEmploymentType();
        String employer = application.getEmployerName();

        if (Application.EmploymentType.FULL_TIME.equals(empType)) {
            if (isGovernmentOrLargeCorp(employer)) return 100.0;
            return 80.0; // SME
        }
        if (Application.EmploymentType.SELF_EMPLOYED.equals(empType)) {
            if (application.getEmploymentDurationMonths() >= 24) return 70.0;
            return 50.0; // New business
        }
        if (Application.EmploymentType.FREELANCER.equals(empType)) return 40.0;
        return 30.0;
    }

    private static double calculateIncomeTrendScore(Application application) {
        // Analyze income trend from bank statements
        // For now, return default
        return 80.0; // Assume stable
    }


    /**
     * Calculate Employment Stability Score (0-100)

      CH = (Past_Loans × 0.4) + (Active_Loans × 0.3) +
           (Repayment × 0.25) + (Inquiries × 0.05)
     */
    private static double calculateEmploymentStabilityScore(Application application) {
        // 1. Duration (50%)
        double duration = calculateEmploymentDurationScore(
                application.getEmploymentDurationMonths());

        // 2. Employer Type (30%)
        double employerType = calculateEmployerTypeScore(
                application.getEmployerName());

        // 3. Industry (15%)
        double industry = calculateIndustryScore(application.getIndustry());

        // 4. Role (5%)
        double role = calculateRoleScore(application.getJobTitle());

        return (duration * 0.5) +
                (employerType * 0.3) +
                (industry * 0.15) +
                (role * 0.05);
    }

    private static double calculateEmploymentDurationScore(Integer months) {
        if (months == null) return 30.0;

        if (months >= 36) return 100.0;
        if (months >= 24) return 85.0;
        if (months >= 12) return 70.0;
        if (months >= 6) return 50.0;
        return 30.0;
    }

    private static double calculateEmployerTypeScore(String employer) {
        if (isGovernment(employer)) return 100.0;
        if (isFortune500(employer)) return 90.0;
        if (isEstablishedSME(employer)) return 75.0;
        if (isSME(employer)) return 60.0;
        return 40.0; // Startup
    }

    private static double calculateIndustryScore(String industry) {
        if (industry == null) return 70.0;

        industry = industry.toUpperCase();

        if (industry.contains("HEALTH") || industry.contains("EDUCATION") ||
                industry.contains("GOVERNMENT")) return 100.0;
        if (industry.contains("IT") || industry.contains("FINANCE") ||
                industry.contains("FMCG")) return 85.0;
        if (industry.contains("MANUFACTURING") || industry.contains("RETAIL")) return 70.0;
        if (industry.contains("REAL ESTATE") || industry.contains("CONSTRUCTION")) return 60.0;
        return 50.0; // Hospitality, Travel
    }

    private static double calculateRoleScore(String jobTitle) {
        if (jobTitle == null) return 70.0;

        jobTitle = jobTitle.toUpperCase();

        if (jobTitle.contains("MANAGER") || jobTitle.contains("DIRECTOR") ||
                jobTitle.contains("VP") || jobTitle.contains("HEAD")) return 100.0;
        if (jobTitle.contains("SENIOR") || jobTitle.contains("LEAD")) return 85.0;
        if (jobTitle.contains("SPECIALIST") || jobTitle.contains("ENGINEER")) return 70.0;
        return 60.0; // Junior
    }


    /**
     * Calculate Credit History Score (0-100)
     */
    private static double calculateCreditHistoryScore(Application application) {

        // 1. Past Loans (40%)
        double pastLoans = calculatePastLoansScore(application.getClosedLoansCount());

        // 2. Active Loans (30%)
        double activeLoans = calculateActiveLoansScore(application.getActiveLoansCount());

        // 3. Repayment (25%)
        double repayment = calculateRepaymentScore(application.getOnTimePaymentPercentage());

        // 4. Inquiries (5%)
        double inquiries = calculateInquiriesScore(application.getInquiriesLast6Months());

        return (pastLoans * 0.4) +
                (activeLoans * 0.3) +
                (repayment * 0.25) +
                (inquiries * 0.05);
    }

    private static double calculatePastLoansScore(Integer closedLoans) {
        if (closedLoans == null) return 50.0; // New customer

        if (closedLoans >= 3) return 100.0;
        if (closedLoans == 2) return 85.0;
        if (closedLoans == 1) return 70.0;
        return 50.0;
    }

    private static double calculateActiveLoansScore(Integer activeLoans) {
        if (activeLoans == null) return 100.0;

        if (activeLoans == 0) return 100.0;
        if (activeLoans == 1) return 85.0;
        if (activeLoans == 2) return 70.0;
        return 50.0; // 3+
    }

    private static double calculateRepaymentScore(BigDecimal onTimePct) {
        if (onTimePct == null) return 50.0;

        double pct = onTimePct.doubleValue();

        if (pct >= 100) return 100.0;
        if (pct >= 95) return 85.0;
        if (pct >= 90) return 70.0;
        if (pct >= 85) return 50.0;
        return 20.0;
    }

    private static double calculateInquiriesScore(Integer inquiries) {
        if (inquiries == null) return 100.0;

        if (inquiries <= 1) return 100.0;
        if (inquiries <= 3) return 80.0;
        if (inquiries <= 5) return 60.0;
        return 30.0; // 6+ = credit hungry
    }

    /**
     * Calculate Collateral Coverage Score (0-100)
     */
    private static double calculateCollateralCoverageScore(Application application) {
        if (Boolean.FALSE.equals(application.getHasCollateral())) {
            return 50.0; // No collateral baseline
        }

        // 1. LTV Score (50%)
        double ltvScore = calculateLTVScore(application);

        // 2. Type Score (30%)
        double typeScore = calculateCollateralTypeScore(application);

        // 3. Liquidity Score (20%)
        double liquidityScore = calculateCollateralLiquidityScore(application);

        return (ltvScore * 0.5) + (typeScore * 0.3) + (liquidityScore * 0.2);
    }

    private static double calculateLTVScore(Application application) {
        if (application.getEstimatedCollateralValue() == null ||
                application.getEstimatedCollateralValue().compareTo(BigDecimal.ZERO) == 0) {
            return 0.0;
        }

        BigDecimal ltv = application.getRequestedAmount()
                .divide(application.getEstimatedCollateralValue(), 4, RoundingMode.HALF_UP)
                .multiply(new BigDecimal("100"));

        double ltvPct = ltv.doubleValue();

        if (ltvPct <= 50) return 100.0;
        if (ltvPct <= 70) return 85.0;
        if (ltvPct <= 80) return 70.0;
        if (ltvPct <= 90) return 50.0;
        return 30.0;
    }

    private static double calculateCollateralTypeScore(Application application) {
        String type = application.getCollateralDescription();
        if (type == null) return 50.0;

        type = type.toUpperCase();

        if (type.contains("REAL ESTATE") && type.contains("URBAN")) return 100.0;
        if (type.contains("GOLD")) return 90.0;
        if (type.contains("REAL ESTATE")) return 85.0;
        if (type.contains("SECURITIES")) return 80.0;
        if (type.contains("VEHICLE")) return 70.0;
        if (type.contains("FIXED DEPOSIT")) return 100.0;
        return 50.0;
    }

    private static double calculateCollateralLiquidityScore(Application application) {
        String type = application.getCollateralDescription();
        if (type == null) return 60.0;

        type = type.toUpperCase();

        if (type.contains("GOLD") || type.contains("FIXED DEPOSIT") ||
                type.contains("SECURITIES")) return 100.0;
        if (type.contains("VEHICLE")) return 80.0;
        return 60.0; // Real estate
    }

    private static String determineAutoScoreGrade(int score) {
        if (score >= 900) return "A+";
        if (score >= 800) return "A";
        if (score >= 700) return "B+";
        if (score >= 600) return "B";
        if (score >= 500) return "C";
        return "D";
    }


    // ==================== CONTINUED IN NEXT FILE ====================
    // Due to length, Risk Score and Recommendations will be in separate files

    // Helper methods

    public static BigDecimal calculateEMI(BigDecimal principal, BigDecimal annualRate,
                                           Integer tenureMonths) {
        if (principal == null || annualRate == null || tenureMonths == null) {
            return BigDecimal.ZERO;
        }

        // Monthly rate
        BigDecimal monthlyRate = annualRate
                .divide(new BigDecimal("100"), 6, RoundingMode.HALF_UP)
                .divide(new BigDecimal("12"), 6, RoundingMode.HALF_UP);

        // EMI = P × r × (1 + r)^n / ((1 + r)^n - 1)
        BigDecimal onePlusR = BigDecimal.ONE.add(monthlyRate);
        BigDecimal power = onePlusR.pow(tenureMonths);

        BigDecimal numerator = principal.multiply(monthlyRate).multiply(power);
        BigDecimal denominator = power.subtract(BigDecimal.ONE);

        if(denominator.compareTo(BigDecimal.ZERO) == 0) return BigDecimal.ZERO;

        return numerator.divide(denominator, 2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateDTI(Application application) {
        BigDecimal monthlyDebt = application.getMonthlyDebtPayments();
        if (monthlyDebt == null) monthlyDebt = BigDecimal.ZERO;

        return monthlyDebt
                .divide(application.getMonthlyIncome(), 4, RoundingMode.HALF_UP)
                .multiply(new BigDecimal("100"));
    }

    private static boolean isGovernmentOrLargeCorp(String employer) {
        return isGovernment(employer) || isFortune500(employer);
    }

    private static boolean isGovernment(String employer) {
        // Check against government database
        return employer != null &&
                (employer.toUpperCase().contains("GOVERNMENT") ||
                        employer.toUpperCase().contains("MINISTRY") ||
                        employer.toUpperCase().contains("BỘ "));
    }

    private static boolean isFortune500(String employer) {
        // Check against Fortune 500 list
        // Simplified for demo
        return employer != null && employer.length() > 10;
    }

    private static boolean isEstablishedSME(String employer) {
        // Check company age > 10 years
        return true; // Simplified
    }

    private static boolean isSME(String employer) {
        return employer != null;
    }

}
