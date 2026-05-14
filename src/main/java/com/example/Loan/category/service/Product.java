package com.example.Loan.category.service;

import com.example.Loan.category.dto.CategoryItem;
import com.example.Loan.product.models.LoanProduct;

import java.util.List;

public interface Product {

    List<CategoryItem> getRangeTenure();

    List<CategoryItem> getRangeAmount();

    List<CategoryItem> getRangeInterest();
}
