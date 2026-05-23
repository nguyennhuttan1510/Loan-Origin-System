package com.example.Loan.loan.service;

import com.example.Loan.loan.dto.CreateLoanRequest;
import com.example.Loan.loan.dto.CreateLoanResponse;
import com.example.Loan.loan.mapper.LoanMapper;
import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.model.Loan;
import com.example.Loan.loan.repository.LoanRepository;
import com.example.Loan.product.models.LoanProduct;
import com.example.Loan.product.service.LoanProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LoanService {

    private final LoanRepository loanRepository;
    private final ApplicationService applicationService;
    private final LoanProductService loanProductService;
    private final LoanMapper loanMapper;

    public CreateLoanResponse createLoan (CreateLoanRequest createLoanRequest) {

        Application application = applicationService.getApplication(createLoanRequest.getLoanApplicationId());
        LoanProduct loanProduct = application.getLoanProduct();

        Loan loan = Loan.builder()
                .loanNumber(UUID.randomUUID().toString())
                .borrower(application.getBorrowerId())
                .loanProduct(loanProduct)
                .approvedAmount(application.getRecommendedAmount())
                .loanApplication(application)
                .interestRate(application.getRecommendedInterestRate())
                .interestRateType(loanProduct.getInterestRateType())
                .interestCalculationMethod(loanProduct.getInterestCalculationMethod())
                .tenureMonths(application.getRecommendedTenureMonths())
                .repaymentFrequency(loanProduct.getDefaultRepaymentFrequency())
                .status(Loan.LoanStatus.APPROVED)
                .approvalDate(LocalDate.now())
                .hasGuarantor(application.getHasGuarantor())
                .hasCollateral(application.getHasCollateral())
                .prepaymentAllowed(loanProduct.getAllowPrepayment())
                .isRestructured(false)
                .build();
        loanRepository.save(loan);
        return loanMapper.toDto(loan);
    }

}
