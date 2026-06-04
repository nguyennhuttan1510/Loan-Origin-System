package com.example.Loan.category.initializer;

import com.example.Loan.category.model.CategoryOption;
import com.example.Loan.category.repository.CategoryOptionRepository;
import com.example.Loan.loan.model.Application;
import com.example.Loan.product.models.LoanProduct;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryDataInitializerTest {

    @Mock CategoryOptionRepository repo;
    @InjectMocks CategoryDataInitializer initializer;

    @BeforeEach
    void setUp() {
        // non-enum categories: skip (existsByCategoryId returns true → seed() no-ops)
        when(repo.existsByCategoryId(anyString())).thenReturn(true);
        // enum-backed categories always reseed regardless of existence
    }

    // ── reseedEnum: always deletes then saves ─────────────────────────────

    @Test
    void maritalStatus_deletesBeforeSave() throws Exception {
        initializer.run(null);
        verify(repo, atLeastOnce()).deleteByCategoryId("marital_status");
    }

    @Test
    void employmentStatus_deletesBeforeSave() throws Exception {
        initializer.run(null);
        verify(repo, atLeastOnce()).deleteByCategoryId("employment_status");
    }

    @Test
    void residenceType_deletesBeforeSave() throws Exception {
        initializer.run(null);
        verify(repo, atLeastOnce()).deleteByCategoryId("residence_type");
    }

    @Test
    void repaymentPeriod_deletesBeforeSave() throws Exception {
        initializer.run(null);
        verify(repo, atLeastOnce()).deleteByCategoryId("repayment_period");
    }

    @Test
    void interestRepaymentPeriod_deletesBeforeSave() throws Exception {
        initializer.run(null);
        verify(repo, atLeastOnce()).deleteByCategoryId("interest_repayment_period");
    }

    @Test
    void contractType_deletesBeforeSave() throws Exception {
        initializer.run(null);
        verify(repo, atLeastOnce()).deleteByCategoryId("contract_type");
    }

    @Test
    void educationLevel_deletesBeforeSave() throws Exception {
        initializer.run(null);
        verify(repo, atLeastOnce()).deleteByCategoryId("education_level");
    }

    // ── enum code correctness ─────────────────────────────────────────────

    @SuppressWarnings("unchecked")
    private Set<String> captureCodesFor(String categoryId) throws Exception {
        ArgumentCaptor<List<CategoryOption>> captor = ArgumentCaptor.forClass(List.class);
        initializer.run(null);
        verify(repo, atLeastOnce()).saveAll(captor.capture());
        return captor.getAllValues().stream()
                .flatMap(List::stream)
                .filter(o -> categoryId.equals(o.getCategoryId()))
                .map(CategoryOption::getCode)
                .collect(Collectors.toSet());
    }

    @Test
    void maritalStatus_codesMatchEnum() throws Exception {
        Set<String> codes = captureCodesFor("marital_status");
        for (Application.MaritalStatus v : Application.MaritalStatus.values()) {
            assertTrue(codes.contains(v.name()),
                    "marital_status missing code: " + v.name());
        }
    }

    @Test
    void employmentStatus_codesMatchEnum() throws Exception {
        Set<String> codes = captureCodesFor("employment_status");
        for (Application.EmploymentType v : Application.EmploymentType.values()) {
            assertTrue(codes.contains(v.name()),
                    "employment_status missing code: " + v.name());
        }
    }

    @Test
    void residenceType_codesMatchEnum() throws Exception {
        Set<String> codes = captureCodesFor("residence_type");
        for (Application.ResidenceType v : Application.ResidenceType.values()) {
            assertTrue(codes.contains(v.name()),
                    "residence_type missing code: " + v.name());
        }
    }

    @Test
    void repaymentPeriod_codesMatchEnum() throws Exception {
        Set<String> codes = captureCodesFor("repayment_period");
        for (LoanProduct.RepaymentFrequency v : LoanProduct.RepaymentFrequency.values()) {
            assertTrue(codes.contains(v.name()),
                    "repayment_period missing code: " + v.name());
        }
    }

    @Test
    void interestRepaymentPeriod_containsMonthlyAndQuarterly() throws Exception {
        Set<String> codes = captureCodesFor("interest_repayment_period");
        assertTrue(codes.contains("MONTHLY"));
        assertTrue(codes.contains("QUARTERLY"));
    }

    @Test
    void contractType_codesMatchEnum() throws Exception {
        Set<String> codes = captureCodesFor("contract_type");
        for (Application.ContractType v : Application.ContractType.values()) {
            assertTrue(codes.contains(v.name()),
                    "contract_type missing code: " + v.name());
        }
    }

    @Test
    void educationLevel_codesMatchEnum() throws Exception {
        Set<String> codes = captureCodesFor("education_level");
        for (Application.EducationLevel v : Application.EducationLevel.values()) {
            assertTrue(codes.contains(v.name()),
                    "education_level missing code: " + v.name());
        }
    }
}
