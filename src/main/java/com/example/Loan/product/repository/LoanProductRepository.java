package com.example.Loan.product.repository;

import com.example.Loan.product.models.LoanProduct;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LoanProductRepository extends JpaRepository<LoanProduct, Long> {
    LoanProduct findLoanProductsById(Long id);
    Optional<LoanProduct> findByProductName(String productName);
//    public List<LoanProduct> findLoanProductsBy();
}
