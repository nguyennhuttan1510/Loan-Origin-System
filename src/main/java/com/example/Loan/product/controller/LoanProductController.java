package com.example.Loan.product.controller;

import com.example.Loan.product.dto.DocumentProductResponse;
import com.example.Loan.product.dto.ProductResponse;
import com.example.Loan.product.service.LoanProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/loan-product")
@RequiredArgsConstructor
public class LoanProductController {

    private final LoanProductService loanProductService;

    @GetMapping("")
    public ResponseEntity<List<ProductResponse>> getProducts() {
        try {
            return ResponseEntity.ok().body(loanProductService.getProducts());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/{productId}/documents")
    public ResponseEntity<DocumentProductResponse> getDocumentRequiredProduct(@PathVariable Long productId) {
        return ResponseEntity.ok().body(loanProductService.getDocumentRequiredProduct(productId));
    }
}
