package com.example.Loan.product.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DocumentProductResponse {
    private String[] documents;
}
