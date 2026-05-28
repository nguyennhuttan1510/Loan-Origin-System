package com.example.Loan.category.controller;

import com.example.Loan.category.dto.CategoryItem;
import com.example.Loan.category.dto.CategoryOptionDto;
import com.example.Loan.category.dto.CategoryProduct;
import com.example.Loan.category.dto.CategoryProductItem;
import com.example.Loan.category.mapper.CategoryMapper;
import com.example.Loan.category.service.CategoryService;
import com.example.Loan.core.exception.BadRequestException;
import com.example.Loan.product.dto.ProductResponse;
import com.example.Loan.utils.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @GetMapping("/products")
    @PreAuthorize("permitAll")
    public ResponseEntity<ApiResponse<List<CategoryProductItem>>> getProducts() {
        return ResponseEntity.ok().body(new ApiResponse<>(true, "get products success", null, categoryMapper.productsDto(categoryService.getAllLoanProduct())));
    }

    @GetMapping("/product/{id}")
    @PreAuthorize("permitAll")
    public ResponseEntity<ApiResponse<ProductResponse>> getProducts(@PathVariable Long id) throws BadRequestException {
        return ResponseEntity.ok().body(new ApiResponse<>(true, "get product success", null, categoryService.getProduct(id)));
    }

    @GetMapping("/product/{id}/properties")
    @PreAuthorize("permitAll")
    public ResponseEntity<ApiResponse<CategoryProduct>> getProducts(@PathVariable Long id, @RequestParam("type") List<String> type) throws BadRequestException {
        return ResponseEntity.ok().body(new ApiResponse<>(true, "get properties product success", null, categoryService.getRangePropertyOfProduct(id, type)));
    }

    @GetMapping("/roles")
    @PreAuthorize("permitAll")
    public ResponseEntity<ApiResponse<List<CategoryItem>>> getRoles() throws BadRequestException {
        return ResponseEntity.ok().body(new ApiResponse<>(true, "get roles success", null, categoryService.getRoles()));
    }

    @GetMapping("/options/{categoryId}")
    @PreAuthorize("permitAll")
    public ResponseEntity<ApiResponse<List<CategoryOptionDto>>> getCategoryOptions(
            @PathVariable String categoryId) throws BadRequestException {
        return ResponseEntity.ok(new ApiResponse<>(
                true, "get category options success", null,
                categoryService.getOptions(categoryId)));
    }
}
