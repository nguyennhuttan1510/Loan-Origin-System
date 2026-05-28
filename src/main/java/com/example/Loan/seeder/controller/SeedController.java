package com.example.Loan.seeder.controller;

import com.example.Loan.seeder.service.LoanApplicationSeederServiceImpl;
import com.example.Loan.utils.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/seeder")
@RequiredArgsConstructor
public class SeedController {

    private final LoanApplicationSeederServiceImpl loanApplicationSeederService;

    @GetMapping("/application")
    public ResponseEntity getSeedLoanApplication () {
        return ResponseEntity.ok().body(new ApiResponse(true, "get success seed", null, loanApplicationSeederService.getSeeder()));
    }
}
