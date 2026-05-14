package com.example.Loan.category.service.impl;

import com.example.Loan.category.dto.CategoryItem;
import com.example.Loan.category.service.Product;
import com.example.Loan.product.models.LoanProduct;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ProductImpl implements Product {

    private final LoanProduct product;

    public ProductImpl(LoanProduct product) {
        this.product = product;
    }

    public List<CategoryItem> getRangeAmount() {
        ArrayList<CategoryItem> amount = new ArrayList<>();
        BigDecimal STEP = new BigDecimal(1000000);
        for (BigDecimal i = product.getMinLoanAmount(); i.compareTo(product.getMaxLoanAmount()) < 0; i = i.add(STEP)) {
            amount.add(CategoryItem.builder().name(String.valueOf(i)).value(String.valueOf(i)).build());
        }
        return amount;
    }

    public List<CategoryItem> getRangeTenure() {
        ArrayList<CategoryItem> tenures = new ArrayList<>();
        int STEP = 3;
        for (int i = product.getMinTenureMonths(); i <= product.getMaxTenureMonths(); i = i + STEP) {
            tenures.add(CategoryItem.builder().name(String.valueOf(i)).value(String.valueOf(i)).build());
        }
        return tenures;
    }

    public List<CategoryItem> getRangeInterest() {
        ArrayList<CategoryItem> interest = new ArrayList<>();
        BigDecimal STEP = new BigDecimal("0.1");
        for (BigDecimal i = product.getMinInterestRate(); i.compareTo(product.getMaxInterestRate()) < 0; i = i.add(STEP)) {
            interest.add(CategoryItem.builder().name(String.valueOf(i)).value(String.valueOf(i)).build());
        }
        return interest;
    }
}
