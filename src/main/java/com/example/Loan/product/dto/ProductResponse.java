package com.example.Loan.product.dto;

import com.example.Loan.product.models.LoanProduct;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ProductResponse {
    private Long id;

    private String productCode;

    private String productName;

    private LoanProduct.LoanType type;

    private BigDecimal minLoanAmount;

    private BigDecimal maxLoanAmount;

    private BigDecimal loanAmountMultiple;

    private BigDecimal minInterestRate;

    private BigDecimal maxInterestRate;
}
