package com.example.Loan.category.service;

import com.example.Loan.authentication.model.Role;
import com.example.Loan.authentication.service.RoleService;
import com.example.Loan.category.dto.CategoryItem;
import com.example.Loan.category.dto.CategoryProduct;
import com.example.Loan.category.service.impl.ProductImpl;
import com.example.Loan.core.exception.AppException;
import com.example.Loan.core.exception.BadRequestException;
import com.example.Loan.core.exception.ErrorCode;
import com.example.Loan.loan.service.ApplicationService;
import com.example.Loan.product.dto.ProductResponse;
import com.example.Loan.product.mapper.LoanProductMapper;
import com.example.Loan.product.models.LoanProduct;
import com.example.Loan.product.service.LoanProductService;
import com.example.Loan.user.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final LoanProductService loanProductService;
    private final RoleService roleService;
    private final LoanProductMapper loanProductMapper;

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
        if(property.contains("tenure")) {
            builder.tenures(productImpl.getRangeTenure());
        }
        if (property.contains("amount")) {
            builder.amounts(productImpl.getRangeAmount());
        }
        return builder.build();
    }

    public List<Role> getRoles (User user) throws BadRequestException {
        return roleService.getRolesAssignment(user);
    }
}
