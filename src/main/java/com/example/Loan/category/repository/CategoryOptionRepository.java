package com.example.Loan.category.repository;

import com.example.Loan.category.model.CategoryOption;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryOptionRepository extends JpaRepository<CategoryOption, Long> {
    List<CategoryOption> findByCategoryIdOrderByIdAsc(String categoryId);
    boolean existsByCategoryId(String categoryId);
    void deleteByCategoryId(String categoryId);
}
