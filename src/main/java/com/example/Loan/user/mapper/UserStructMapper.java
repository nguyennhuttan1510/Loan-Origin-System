package com.example.Loan.user.mapper;

import com.example.Loan.loan.model.Application;
import com.example.Loan.user.dto.UpdateStaffRequest;
import com.example.Loan.user.model.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserStructMapper {

    @BeanMapping(nullValuePropertyMappingStrategy =
            NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "roles", ignore = true)
    User updateStaffFromDto(
            UpdateStaffRequest dto,
            @MappingTarget User entity
    );

}
