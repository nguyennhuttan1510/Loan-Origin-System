package com.example.Loan.loan.service;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class RecommendationResult {
    private BigDecimal recommendAmount;

    private BigDecimal recommendInterestRate;

    private Integer recommendTenure;

    private BigDecimal recommendEMI;
}
