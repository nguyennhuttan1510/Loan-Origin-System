package com.example.Loan.product.service;

import com.example.Loan.product.dto.DocumentProductResponse;
import com.example.Loan.product.dto.ProductResponse;
import com.example.Loan.product.mapper.LoanProductMapper;
import com.example.Loan.product.models.LoanProduct;
import com.example.Loan.product.repository.LoanProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanProductService {

    private final LoanProductRepository loanProductRepository;

    private final LoanProductMapper loanProductMapper;

    public List<ProductResponse> getProducts() {
        List<LoanProduct> loanProducts = loanProductRepository.findAll();
        return loanProducts.stream()
                .map(loanProductMapper::toDTO)
                .toList();
    }

    public LoanProduct getProduct(Long id) {
        return loanProductRepository.findLoanProductsById(id);
    }

    public LoanProduct getProductByName(String productName) {
        return loanProductRepository.findByProductName(productName)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sản phẩm: " + productName));
    }

    public DocumentProductResponse getDocumentRequiredProduct(Long productId) {
        LoanProduct loanProduct = loanProductRepository.findById(productId).orElseThrow();
        return loanProductMapper.toDocumentRequiredDTO(loanProduct);
    }

//    public
}
