package com.example.Loan.user.dto;

import com.example.Loan.category.dto.CategoryItem;
import com.example.Loan.user.model.User;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@SuperBuilder
@NoArgsConstructor
public class StaffResponse {
    private Long id;

    private String username;

    private String phone;

    private List<String> departments;

    private List<CategoryItem> roles;

    private Boolean active;

    private String fullName;

}
