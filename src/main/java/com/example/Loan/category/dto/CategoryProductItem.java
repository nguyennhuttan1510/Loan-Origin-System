package com.example.Loan.category.dto;


import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
public class CategoryProductItem extends CategoryItem {

    private String code;

}
