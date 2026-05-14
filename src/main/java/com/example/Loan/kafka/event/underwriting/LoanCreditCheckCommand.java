package com.example.Loan.kafka.event.underwriting;

import com.example.Loan.kafka.event.LoanEvent;
import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.model.CustomerLoan;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;

@EqualsAndHashCode(callSuper = true)
@Data
public class LoanCreditCheckCommand extends LoanEvent {

    private Long customerLoanId;
    private CustomerLoan customerLoan;
    private Application application;

    public LoanCreditCheckCommand(String eventId, Long applicationId, Long customerLoanId, Instant occurredAt) {
        super(eventId, applicationId, occurredAt);
        this.customerLoanId = customerLoanId;
    }
}
