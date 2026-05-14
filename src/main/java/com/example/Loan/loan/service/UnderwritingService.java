package com.example.Loan.loan.service;

import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.model.CustomerLoan;

public class UnderwritingService {
    private UnderwritingService() {
        /* This utility class should not be instantiated */
    }


    public static UnderwritingResult calculateUnderwriting(Application application) {
        UnderwritingResult result = new UnderwritingResult();

        // Auto Score
        AutoScoreResult autoScoreResult = AutoScoreEngineer.calculateAutoScore(application);
        result.setAutoScore(autoScoreResult);
        // Risk Score
        RiskScoreResult riskScoreResult = RiskScoreEngineer.calculateRiskScore(application);
        result.setRiskScore(riskScoreResult);
        // Recommend
        RecommendationResult recommendationResult = RecommendationEngineer.calculateRecommend(application);
        result.setRecommendationResult(recommendationResult);
        // Decision
        DecisionResult decisionResult = DecisionEngineer.calculateDecision(application);
        result.setDecisionResult(decisionResult);

        return result;
    }
}
