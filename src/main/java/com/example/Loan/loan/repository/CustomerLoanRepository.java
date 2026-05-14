package com.example.Loan.loan.repository;

import com.example.Loan.loan.model.CustomerLoan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerLoanRepository extends JpaRepository<CustomerLoan, Long> {
    CustomerLoan findByApplicationId(Long applicationId);
}
