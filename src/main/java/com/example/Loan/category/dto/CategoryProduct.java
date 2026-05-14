package com.example.Loan.category.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CategoryProduct {
    private Long id;

    private String name;

    private List<CategoryItem> tenures;

    private List<CategoryItem> amounts;
}
