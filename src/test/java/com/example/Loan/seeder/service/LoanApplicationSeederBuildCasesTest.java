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

    private static final Set<String> VALID_GENDER =
            Arrays.stream(Application.Gender.values())
                  .map(Enum::name).collect(Collectors.toSet());

    private static final Set<String> VALID_BIDV_RELATIONSHIP =
            Arrays.stream(Application.BidvRelationship.values())
                  .map(Enum::name).collect(Collectors.toSet());

    private static final Set<String> VALID_LOAN_METHOD =
            Arrays.stream(Application.LoanMethod.values())
                  .map(Enum::name).collect(Collectors.toSet());

    private static final Set<String> VALID_PRINCIPAL_REPAYMENT_METHOD =
            Arrays.stream(Application.PrincipalRepaymentMethod.values())
                  .map(Enum::name).collect(Collectors.toSet());

    private static final Set<String> VALID_COLLATERAL_TYPE =
            Arrays.stream(Application.CollateralType.values())
                  .map(Enum::name).collect(Collectors.toSet());

    private static final Set<String> VALID_COLLATERAL_OWNER_TYPE =
            Arrays.stream(Application.CollateralOwnerType.values())
                  .map(Enum::name).collect(Collectors.toSet());

    private static final Set<String> VALID_INSURANCE_PACKAGE =
            Arrays.stream(Application.InsurancePackage.values())
                  .map(Enum::name).collect(Collectors.toSet());

    private static final Set<String> VALID_INSURANCE_PAYMENT_METHOD =
            Arrays.stream(Application.InsurancePaymentMethod.values())
                  .map(Enum::name).collect(Collectors.toSet());

    @Test
    void allCases_gender_isValidEnumName() {
        List<LoanApplicationSeed> cases = seeder.buildCases();
        for (LoanApplicationSeed c : cases) {
            assertTrue(VALID_GENDER.contains(c.getGender()),
                    c.getApplicationNumber() + " has invalid gender: " + c.getGender());
        }
    }

    @Test
    void allCases_bidvRelationship_isValidEnumName() {
        List<LoanApplicationSeed> cases = seeder.buildCases();
        for (LoanApplicationSeed c : cases) {
            String val = c.getBidvRelationship();
            if (val != null && !val.isEmpty()) {
                assertTrue(VALID_BIDV_RELATIONSHIP.contains(val),
                        c.getApplicationNumber() + " has invalid bidvRelationship: " + val);
            }
        }
    }

    @Test
    void allCases_loanMethod_isValidEnumName() {
        List<LoanApplicationSeed> cases = seeder.buildCases();
        for (LoanApplicationSeed c : cases) {
            String val = c.getLoanMethod();
            if (val != null && !val.isEmpty()) {
                assertTrue(VALID_LOAN_METHOD.contains(val),
                        c.getApplicationNumber() + " has invalid loanMethod: " + val);
            }
        }
    }

    @Test
    void allCases_principalRepaymentMethod_isValidEnumName() {
        List<LoanApplicationSeed> cases = seeder.buildCases();
        for (LoanApplicationSeed c : cases) {
            String val = c.getPrincipalRepaymentMethod();
            if (val != null && !val.isEmpty()) {
                assertTrue(VALID_PRINCIPAL_REPAYMENT_METHOD.contains(val),
                        c.getApplicationNumber() + " has invalid principalRepaymentMethod: " + val);
            }
        }
    }

    @Test
    void allCases_collateralType_isValidEnumNameOrNull() {
        List<LoanApplicationSeed> cases = seeder.buildCases();
        for (LoanApplicationSeed c : cases) {
            String val = c.getCollateralType();
            if (val != null && !val.isEmpty()) {
                assertTrue(VALID_COLLATERAL_TYPE.contains(val),
                        c.getApplicationNumber() + " has invalid collateralType: " + val);
            }
        }
    }

    @Test
    void allCases_collateralOwnerType_isValidEnumNameOrNull() {
        List<LoanApplicationSeed> cases = seeder.buildCases();
        for (LoanApplicationSeed c : cases) {
            String val = c.getCollateralOwnerType();
            if (val != null && !val.isEmpty()) {
                assertTrue(VALID_COLLATERAL_OWNER_TYPE.contains(val),
                        c.getApplicationNumber() + " has invalid collateralOwnerType: " + val);
            }
        }
    }

    @Test
    void allCases_insurancePackage_isValidEnumNameOrNull() {
        List<LoanApplicationSeed> cases = seeder.buildCases();
        for (LoanApplicationSeed c : cases) {
            String val = c.getInsurancePackage();
            if (val != null && !val.isEmpty()) {
                assertTrue(VALID_INSURANCE_PACKAGE.contains(val),
                        c.getApplicationNumber() + " has invalid insurancePackage: " + val);
            }
        }
    }

    @Test
    void allCases_insurancePaymentMethod_isValidEnumNameOrNull() {
        List<LoanApplicationSeed> cases = seeder.buildCases();
        for (LoanApplicationSeed c : cases) {
            String val = c.getInsurancePaymentMethod();
            if (val != null && !val.isEmpty()) {
                assertTrue(VALID_INSURANCE_PAYMENT_METHOD.contains(val),
                        c.getApplicationNumber() + " has invalid insurancePaymentMethod: " + val);
            }
        }
    }
}
