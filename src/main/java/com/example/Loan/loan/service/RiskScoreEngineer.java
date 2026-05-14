package com.example.Loan.loan.service;

/*
* RISK SCORE = (PD × 0.50) + (LGD × 0.30) + (EAD × 0.20)

Where:
- PD = Probability of Default Score
- LGD = Loss Given Default Score
- EAD = Exposure at Default Score

Final RISK SCORE: 0-100 (lower is better)
* */

import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.model.CustomerLoan;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class RiskScoreEngineer {
    private RiskScoreEngineer() {
        /* This utility class should not be instantiated */
    }


    public static RiskScoreResult calculateRiskScore(Application application) {
        RiskScoreResult result = new RiskScoreResult();

        double probabilityScore = calculateProbabilityScore(application);
        result.setProbabilityScore(probabilityScore);

        double lossGivenScore = calculateLossGivenScore(application);
        result.setLossGivenScore(lossGivenScore);

        double exposureScore = calculateExposureScore(application);
        result.setExposureScore(exposureScore);

        double weightedSum = (probabilityScore * 0.5) +
                (lossGivenScore * 0.3) +
                (exposureScore * 0.2);

        int totalRiskScore = (int) Math.round(weightedSum);

        result.setTotalRiskScore(totalRiskScore);

        result.setRiskRate(riskRate(totalRiskScore));

        result.setAction(riskRateAction(totalRiskScore));
        return result;
    }


    /*
    * PD_Score = 100 - ((Auto_Score/1000) × 100)

    Adjustments:
    + Add 10 if DTI > 50%
    + Add 15 if past defaults exist
    + Add 5 if employed < 6 months
    - Subtract 5 if collateral LTV < 50%
    - Subtract 10 if CIC Score > 750

    Final PD_Score: Max(0, Min(100, PD_Score))
    */
    private static double calculateProbabilityScore(Application application) {
        BigDecimal baseScore = BigDecimal.valueOf(100).subtract(BigDecimal.valueOf(application.getAutoScoreTotal())
                .divide(BigDecimal.valueOf(1000), 2, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100)));

        if(AutoScoreEngineer.calculateDTI(application).compareTo(BigDecimal.valueOf(50)) > 0) {
            baseScore = baseScore.add(BigDecimal.valueOf(10));
        }
        if(Boolean.TRUE.equals(application.getHasDefaultHistory())) {
            baseScore = baseScore.add(BigDecimal.valueOf(15));
        }
        if(application.getEmploymentDurationMonths() < 6) {
            baseScore = baseScore.add(BigDecimal.valueOf(5));
        }
        if(application.getCicScore() != null && application.getCicScore() > 750) {
            baseScore = baseScore.subtract(BigDecimal.valueOf(10));
        }
        return baseScore.doubleValue();
    }

    /*
    * LGD_Score = 100 - Collateral_Coverage%

    If has_collateral:
      LGD_Score = (100 - LTV_Ratio)

    If has_guarantor:
      LGD_Score = LGD_Score × 0.8

    Historical_Recovery_Rate adjustment:
      LGD_Score = LGD_Score × (1 - Historical_Recovery_Rate)

    Examples:
    - No collateral: LGD = 100
    - LTV 70%: LGD = 30
    - LTV 70% + Guarantor: LGD = 24
    */
    private static double calculateLossGivenScore(Application application) {
        if(Boolean.FALSE.equals(application.getHasCollateral())) return 100;
        double lDGScore = 100 - application.calculateLtvRatio();
        if(Boolean.TRUE.equals(application.getHasGuarantor())) {
            lDGScore = lDGScore * 0.8;
        }
        return lDGScore;
    }


    /*
    * EAD_Score = (Loan_Amount / Annual_Income) × 100

    If Loan_Amount > Annual_Income × 5:
      EAD_Score += 20

    If Tenure > 10 years:
      EAD_Score += 10

    If unsecured loan:
      EAD_Score += 15

    Final EAD_Score: Max(0, Min(100, EAD_Score))
    * */
    private static double calculateExposureScore(Application application) {
        double EAD_Score = (application.getRequestedAmount().divide(application.calculateAnnualIncome(), 2, RoundingMode.HALF_UP))
                .multiply(new BigDecimal(100)).doubleValue();
        if(application.getRequestedAmount().compareTo(application.calculateAnnualIncome().multiply(new BigDecimal(5))) > 0) {
            EAD_Score = EAD_Score + 20;
        }
        if(application.getRequestedTenureMonths() > 10){
            EAD_Score = EAD_Score + 10;
        }
        return EAD_Score;
    }

    // ================================================================
    // HELP METHOD

    private static Application.RiskRating riskRate(int riskScore){
        if (riskScore < 21) return Application.RiskRating.VERY_LOW;
        if (riskScore < 36) return Application.RiskRating.LOW;
        if (riskScore < 51) return Application.RiskRating.MEDIUM;
        if (riskScore < 66) return Application.RiskRating.HIGH;
        return Application.RiskRating.VERY_HIGH;
    }

    private static String riskRateAction(int riskScore){
        if (riskScore < 21) return "Auto";
        if (riskScore < 36) return "Auto";
        if (riskScore < 51) return "Manual";
        if (riskScore < 66) return "Manual";
        return "Reject";
    }
}
