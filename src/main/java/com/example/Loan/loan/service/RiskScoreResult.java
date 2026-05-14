package com.example.Loan.loan.service;

import com.example.Loan.loan.model.Application;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RiskScoreResult {
    private double probabilityScore;

    private double lossGivenScore;

    private double exposureScore;

    private int totalRiskScore;

    private Application.RiskRating riskRate;

    private String action;

    private BigDecimal defaultProb;

}
