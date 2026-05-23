package com.example.Loan.category.mapper;

import com.example.Loan.category.dto.CategoryProductItem;
import com.example.Loan.product.dto.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class CategoryMapper {

    public List<CategoryProductItem> productsDto(List<ProductResponse> product) {
        return mapList(product, this::toDto);
    }

    public CategoryProductItem toDto(ProductResponse product) {
        return CategoryProductItem.builder()
                .name(product.getProductName())
                .value(product.getId().toString())
                .code(product.getProductCode())
                .build();
    }

    public <T, R> List<R> mapList(List<T> list, Function<T, R> mapper) {
        return list.stream()
                .map(mapper)
                .toList();
    }
}
