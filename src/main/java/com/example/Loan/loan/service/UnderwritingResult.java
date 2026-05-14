package com.example.Loan.loan.service;

import lombok.Data;

@Data
public class UnderwritingResult {
    private AutoScoreResult autoScore;

    private RiskScoreResult riskScore;

    private RecommendationResult recommendationResult;

    private DecisionResult decisionResult;

}
