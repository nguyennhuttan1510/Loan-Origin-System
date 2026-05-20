package com.example.Loan.config;

import com.example.Loan.seeder.service.LoanApplicationSeederServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DemoDataSeeder implements ApplicationRunner {

    public final LoanApplicationSeederServiceImpl loanApplicationSeederService;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        loanApplicationSeederService.applyToStore();
    }



}
