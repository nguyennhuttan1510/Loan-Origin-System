package com.example.Loan.loan.repository;

import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface LoanApplicationRepository extends JpaRepository<Application, Long> {
    Application loan(Loan loan);

    boolean existsByIdAndAssignedTo_Id(Long loanId, Long userId);

    @Modifying
    @Query("""
        UPDATE Application l
        SET l.status = :status
        WHERE l.id = :id
    """)
    int updateStatus(Long id, Application.ApplicationStatus status);
}
