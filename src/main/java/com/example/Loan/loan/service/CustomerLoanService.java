package com.example.Loan.loan.service;

import com.example.Loan.loan.model.CustomerLoan;
import com.example.Loan.loan.repository.CustomerLoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerLoanService {
    private final CustomerLoanRepository customerLoanRepository;

    public CustomerLoan getCustomerLoan(Long applicationId) {
        return customerLoanRepository.findByApplicationId(applicationId);
    }
}
