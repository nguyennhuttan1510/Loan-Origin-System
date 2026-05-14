package com.example.Loan.loan.controller;


import com.example.Loan.loan.dto.CreateLoanRequest;
import com.example.Loan.loan.dto.CreateLoanResponse;
import com.example.Loan.loan.service.LoanService;
import com.example.Loan.utils.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/loan")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','RISK_MANAGER','RISK_STAFF')" +
            " and hasPermission(#id, 'LOAN', 'view')")
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<CreateLoanResponse>> createLoan( @RequestBody CreateLoanRequest createLoanRequest) {
        try {
            return ResponseEntity.ok().body(new ApiResponse<>(true, "create success", null, loanService.createLoan(createLoanRequest)));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }
}
