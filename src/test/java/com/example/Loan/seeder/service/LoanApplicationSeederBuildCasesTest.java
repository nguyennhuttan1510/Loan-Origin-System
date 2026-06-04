package com.example.Loan.seeder.service;

import com.example.Loan.loan.model.Application;
import com.example.Loan.product.models.LoanProduct;
import com.example.Loan.seeder.model.LoanApplicationSeed;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.core.StringRedisTemplate;
import tools.jackson.databind.ObjectMapper;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class LoanApplicationSeederBuildCasesTest {

    @Mock StringRedisTemplate redisTemplate;
    @Mock ObjectMapper objectMapper;
    @InjectMocks LoanApplicationSeederServiceImpl seeder;

    private static final Set<String> VALID_MARITAL_STATUS =
            Arrays.stream(Application.MaritalStatus.values())
                  .map(Enum::name).collect(Collectors.toSet());

    private static final Set<String> VALID_EMPLOYMENT_TYPE =
            Arrays.stream(Application.EmploymentType.values())
                  .map(Enum::name).collect(Collectors.toSet());

    private static final Set<String> VALID_CONTRACT_TYPE =
            Arrays.stream(Application.ContractType.values())
                  .map(Enum::name).collect(Collectors.toSet());

    private static final Set<String> VALID_RESIDENCE_TYPE =
            Arrays.stream(Application.ResidenceType.values())
                  .map(Enum::name).collect(Collectors.toSet());

    private static final Set<String> VALID_REPAYMENT_FREQUENCY =
            Arrays.stream(LoanProduct.RepaymentFrequency.values())
                  .map(Enum::name).collect(Collectors.toSet());

    @Test
    void allCases_maritalStatus_isValidEnumName() {
        List<LoanApplicationSeed> cases = seeder.buildCases();
        for (LoanApplicationSeed c : cases) {
            String val = c.getMaritalStatus();
            assertTrue(VALID_MARITAL_STATUS.contains(val),
                    c.getApplicationNumber() + " has invalid maritalStatus: " + val);
        }
    }

    @Test
    void allCases_employmentType_isValidEnumName() {
        List<LoanApplicationSeed> cases = seeder.buildCases();
        for (LoanApplicationSeed c : cases) {
            String val = c.getEmploymentType();
            assertTrue(VALID_EMPLOYMENT_TYPE.contains(val),
                    c.getApplicationNumber() + " has invalid employmentType: " + val);
        }
    }

    @Test
    void allCases_contractType_isValidEnumNameOrNull() {
        List<LoanApplicationSeed> cases = seeder.buildCases();
        for (LoanApplicationSeed c : cases) {
            String val = c.getContractType();
            if (val != null && !val.isEmpty()) {
                assertTrue(VALID_CONTRACT_TYPE.contains(val),
                        c.getApplicationNumber() + " has invalid contractType: " + val);
            }
        }
    }

    @Test
    void allCases_residenceType_isValidEnumName() {
        List<LoanApplicationSeed> cases = seeder.buildCases();
        for (LoanApplicationSeed c : cases) {
            String val = c.getResidenceType();
            assertTrue(VALID_RESIDENCE_TYPE.contains(val),
                    c.getApplicationNumber() + " has invalid residenceType: " + val);
        }
    }

    @Test
    void allCases_principalRepaymentPeriod_isValidEnumName() {
        List<LoanApplicationSeed> cases = seeder.buildCases();
        for (LoanApplicationSeed c : cases) {
            String val = c.getPrincipalRepaymentPeriod();
            assertTrue(VALID_REPAYMENT_FREQUENCY.contains(val),
                    c.getApplicationNumber() + " has invalid principalRepaymentPeriod: " + val);
        }
    }

    @Test
    void allCases_interestRepaymentPeriod_isValidEnumName() {
        List<LoanApplicationSeed> cases = seeder.buildCases();
        for (LoanApplicationSeed c : cases) {
            String val = c.getInterestRepaymentPeriod();
            assertTrue(VALID_REPAYMENT_FREQUENCY.contains(val),
                    c.getApplicationNumber() + " has invalid interestRepaymentPeriod: " + val);
        }
    }
}
