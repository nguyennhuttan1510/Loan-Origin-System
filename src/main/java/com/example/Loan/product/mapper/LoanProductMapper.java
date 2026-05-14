package com.example.Loan.product.mapper;

import com.example.Loan.product.dto.DocumentProductResponse;
import com.example.Loan.product.dto.ProductResponse;
import com.example.Loan.product.models.LoanProduct;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class LoanProductMapper {
    public ProductResponse toDTO(LoanProduct loanProduct) {
        return ProductResponse.builder()
                .id(loanProduct.getId())
                .type(loanProduct.getLoanType())
                .productName(loanProduct.getProductName())
                .productCode(loanProduct.getProductCode())
                .maxLoanAmount(loanProduct.getMaxLoanAmount())
                .minLoanAmount(loanProduct.getMinLoanAmount())
                .maxInterestRate(loanProduct.getMaxInterestRate())
                .minInterestRate(loanProduct.getMinInterestRate())
                .loanAmountMultiple(loanProduct.getLoanAmountMultiple())
                .build();
    }

    public DocumentProductResponse toDocumentRequiredDTO(LoanProduct loanProduct) {
        ObjectMapper mapper = new ObjectMapper();
        String[] documents = mapper.readValue(loanProduct.getRequiredDocuments(), String[].class);
        return DocumentProductResponse.builder()
                .documents(documents).build();
    }
}
