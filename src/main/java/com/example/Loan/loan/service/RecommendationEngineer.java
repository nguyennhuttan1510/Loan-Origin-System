package com.example.Loan.loan.service;

import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.model.CustomerLoan;
import com.example.Loan.product.models.LoanProduct;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class RecommendationEngineer {
    private RecommendationEngineer() {
        /* This utility class should not be instantiated */
    }


    public static RecommendationResult calculateRecommend(Application application) {
        RecommendationResult result = new RecommendationResult();

        BigDecimal recommendAmount = calculateRecommendAmount(application);
        result.setRecommendAmount(recommendAmount);

        BigDecimal recommendInterestRate = calculateRecommendInterestRate(application);
        result.setRecommendInterestRate(recommendInterestRate);

        Integer recommendTenure = calculateRecommendTenure(application);
        result.setRecommendTenure(recommendTenure);

        result.setRecommendEMI(AutoScoreEngineer.calculateEMI(recommendAmount, recommendInterestRate, recommendTenure));

        return result;
    }

    private static BigDecimal calculateRecommendAmount(Application application) {
        List<Double> amounts = new ArrayList<>();
        amounts.add(application.getRequestedAmount().doubleValue());
        amounts.add(application.getMonthlyIncome().doubleValue() * 60);
        amounts.add(application.calculateAnnualIncome().doubleValue() * 5);
        double baseAmount = getBaseAmount(application, amounts);

        if(!application.getLoanProduct().isValidLoanAmount(BigDecimal.valueOf(baseAmount))) return BigDecimal.ZERO;
        return BigDecimal.valueOf(baseAmount);

    }

    private static double getBaseAmount(Application application, List<Double> amounts) {
        double baseAmount = amounts.get(0);
        var riskScore = application.getRiskScoreTotal();

        for (double item : amounts) {
            if (item < baseAmount) {
                baseAmount = item;
            }
        }

        if(riskScore >= 0 && riskScore <= 20) baseAmount = baseAmount * 1.0;
        if(riskScore > 20 && riskScore <= 35) baseAmount = baseAmount * 0.9;
        if(riskScore > 35 && riskScore <= 50) baseAmount = baseAmount * 0.7;
        if(riskScore > 50 && riskScore <= 65) baseAmount = baseAmount * 0.5;
        if(riskScore > 65) baseAmount = baseAmount * 0;
        return baseAmount;
    }

    private static BigDecimal calculateRecommendInterestRate(Application application) {
        BigDecimal baseRate = application.getLoanProduct().getDefaultInterestRate();
        BigDecimal riskPremium = new BigDecimal(application.getRiskScoreTotal()).multiply(BigDecimal.valueOf(0.15));

        BigDecimal discount = BigDecimal.ZERO;
        if(application.getAutoScoreTotal() > 599) discount = new BigDecimal("0.5");
        if(application.getAutoScoreTotal() > 699) discount = new BigDecimal("1");
        if(application.getAutoScoreTotal() > 799) discount = new BigDecimal("1.5");
        if(application.getAutoScoreTotal() > 899) discount = new BigDecimal("2");
        BigDecimal recommend = baseRate.add(riskPremium).subtract(discount);
        if(!application.getLoanProduct().isValidInterest(recommend)) return BigDecimal.ZERO;
        return recommend;
    }

    private static Integer calculateRecommendTenure(Application application) {
        int maxTenure = application.getRequestedTenureMonths();
        int totalAgeTenure = application.getAge() + maxTenure / 12;
        if(totalAgeTenure > 65) {
            maxTenure = (65 - application.getAge()) * 12;
        }
        if(application.getRiskScoreTotal() > 50) {
            maxTenure = Math.min(maxTenure, 60);
        }
        if(application.getRiskScoreTotal() > 60) {
            maxTenure = Math.min(maxTenure, 36);
        }
        if(!application.getLoanProduct().isValidTenure(maxTenure)) return 0;
        return maxTenure;
    }

}
