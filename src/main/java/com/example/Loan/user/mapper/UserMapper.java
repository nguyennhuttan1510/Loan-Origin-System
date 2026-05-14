package com.example.Loan.user.mapper;

import com.example.Loan.authentication.model.Role;
import com.example.Loan.category.dto.CategoryItem;
import com.example.Loan.user.dto.StaffDetailResponse;
import com.example.Loan.user.dto.UpdateStaffRequest;
import com.example.Loan.user.dto.StaffResponse;
import com.example.Loan.user.dto.UserResponse;
import com.example.Loan.user.model.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserMapper {
    public UserResponse toDto(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .fullName(user.getName())
                .username(user.getUsername())
                .phoneNumber(user.getPhoneNumber())
                .nationalId(user.getNationalId())
                .type(user.getType().name())
                .build();
    }


    public StaffResponse toStaffDto(User user) {
        return StaffResponse.builder()
                .id(user.getId())
                .fullName(user.getName())
                .username(user.getUsername())
                .phone(user.getPhoneNumber())
                .active(user.getActive())
                .roles(user.getRoles().stream().map(role ->(CategoryItem) CategoryItem.builder().name(role.getName()).value(role.getId().toString()).build()).toList())
                .departments(user.getRoles().stream().map(Role::getDepartment).toList())
                .build();
    }

    public StaffDetailResponse toStaffDetailDto(User user) {
        return StaffDetailResponse.builder()
                .id(user.getId())
                .fullName(user.getName())
                .nationalId(user.getNationalId())
                .national(user.getNational())
                .username(user.getUsername())
                .phone(user.getPhoneNumber())
                .active(user.getActive())
                .roles(user.getRoles().stream().map(role ->(CategoryItem) CategoryItem.builder().name(role.getName()).value(role.getId().toString()).build()).toList())
                .departments(user.getRoles().stream().map(Role::getDepartment).toList())
                .build();
    }

    public List<StaffResponse> toListStaffDto(List<User> users) {
        return users.stream().map(this::toStaffDto).toList();
    }

    public User toEntity(User staff, UpdateStaffRequest payload) {
        staff.setNational(payload.getNational());
        staff.setNationalId(payload.getNationalId());
        staff.setPhoneNumber(payload.getPhoneNumber());
        staff.setActive(payload.getActive());
        return staff;
    }
}
