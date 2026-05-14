package com.example.Loan.loan.mapper;

import com.example.Loan.loan.dto.CreateLoanRequest;
import com.example.Loan.loan.dto.CreateLoanResponse;
import com.example.Loan.loan.model.Loan;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class LoanMapper {

    public CreateLoanResponse toDto(Loan loan) {
        return CreateLoanResponse.builder()
                .id(loan.getId())
                .loanNumber(loan.getLoanNumber())
                .build();
    }

//    public Loan toEntity(CreateLoanRequest payload) {
//        return Loan.builder()
//                .loanNumber(UUID.randomUUID().toString())
//                .borrower(payload.getBorrower())
//                .loanProduct(payload.getLoanProduct())
//                .approvedAmount(payload.getApprovedAmount())
//                .interestRate(payload.getInterestRate())
//                .interestRateType(payload.getInterestRateType())
//                .interestCalculationMethod(payload.getInterestCalculationMethod())
//                .tenureMonths(payload.getTenureMonths())
//                .repaymentFrequency(payload.getRepaymentFrequency())
//                .status(payload.getStatus())
//                .approvalDate(payload.getApprovalDate())
//                .hasGuarantor(payload.getHasGuarantor())
//                .hasCollateral(payload.getHasCollateral())
//                .prepaymentAllowed(payload.getPrepaymentAllowed())
//                .isRestructured(payload.getIsRestructured())
//                .build();
//
//    }
}
