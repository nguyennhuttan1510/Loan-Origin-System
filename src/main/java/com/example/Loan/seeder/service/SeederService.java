package com.example.Loan.seeder.service;

import com.example.Loan.seeder.model.LoanApplicationSeed;

import java.util.List;

public interface SeederService {
    List<LoanApplicationSeed> buildCases();

    void applyToStore();
}
