package com.example.Loan.category.service;

import com.example.Loan.category.dto.CategoryItem;
import com.example.Loan.category.dto.CategoryOptionDto;
import com.example.Loan.category.dto.CategoryProduct;
import com.example.Loan.category.repository.CategoryOptionRepository;
import com.example.Loan.category.service.impl.ProductImpl;
import com.example.Loan.core.exception.BadRequestException;
import com.example.Loan.core.exception.ErrorCode;
import com.example.Loan.product.dto.ProductResponse;
import com.example.Loan.product.mapper.LoanProductMapper;
import com.example.Loan.product.models.LoanProduct;
import com.example.Loan.product.service.LoanProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final LoanProductService loanProductService;
    private final LoanProductMapper loanProductMapper;
    private final CategoryOptionRepository categoryOptionRepository;

    public List<ProductResponse> getAllLoanProduct() {
        return loanProductService.getProducts();
    }

    public ProductResponse getProduct(Long id) {
        return loanProductMapper.toDTO(loanProductService.getProduct(id));
    }

    public CategoryProduct getRangePropertyOfProduct(Long productId, List<String> property) {
        LoanProduct product = loanProductService.getProduct(productId);
        ProductImpl productImpl = new ProductImpl(product);

        var builder = CategoryProduct.builder();
        builder.id(product.getId()).name(product.getProductName());
        if (property.contains("tenure")) {
            builder.tenures(productImpl.getRangeTenure());
        }
        if (property.contains("amount")) {
            builder.amounts(productImpl.getRangeAmount());
        }
        return builder.build();
    }

    /**
     * Role data is now managed by user-service.
     * The BFF no longer has a local roles table — return an empty list.
     * Callers that need role dropdown data should query user-service directly.
     */
    public List<CategoryItem> getRoles() {
        return Collections.emptyList();
    }

    public List<CategoryOptionDto> getOptions(String categoryId) throws BadRequestException {
        if (!categoryOptionRepository.existsByCategoryId(categoryId)) {
            throw new BadRequestException(ErrorCode.CATEGORY_NOT_FOUND);
        }
        return categoryOptionRepository.findByCategoryIdOrderByIdAsc(categoryId)
                .stream()
                .map(opt -> CategoryOptionDto.builder()
                        .title(opt.getTitle())
                        .code(opt.getCode())
                        .description(opt.getDescription())
                        .build())
                .toList();
    }
}
