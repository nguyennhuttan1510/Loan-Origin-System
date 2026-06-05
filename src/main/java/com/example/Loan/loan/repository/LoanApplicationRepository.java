package com.example.Loan.loan.repository;

import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.model.Loan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface LoanApplicationRepository extends JpaRepository<Application, Long> {
    Application loan(Loan loan);

    boolean existsByIdAndCreatedBy(Long loanId, UUID staffId);

    @Modifying
    @Query("""
        UPDATE Application l
        SET l.status = :status
        WHERE l.id = :id
    """)
    int updateStatus(Long id, Application.ApplicationStatus status);

    Page<Application> findByStatusIn(List<Application.ApplicationStatus> statuses, Pageable pageable);

    Page<Application> findByStatusInAndAssignedTo(List<Application.ApplicationStatus> statuses, UUID assignedTo, Pageable pageable);
}
