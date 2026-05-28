package com.example.Loan.category.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CategoryOptionDto {
    private String title;
    private String code;
    private String description;
}
