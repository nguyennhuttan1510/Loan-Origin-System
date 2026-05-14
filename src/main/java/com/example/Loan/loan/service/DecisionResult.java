package com.example.Loan.loan.service;

import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.model.CustomerLoan;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class DecisionResult {
    private Application.DecisionStatus decision;

    private List<String> reasons;

    private String message;
}
