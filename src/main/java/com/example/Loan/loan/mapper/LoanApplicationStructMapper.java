package com.example.Loan.loan.mapper;
import com.example.Loan.loan.dto.*;
import com.example.Loan.loan.model.Application;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface LoanApplicationStructMapper {
        @BeanMapping(nullValuePropertyMappingStrategy =
                NullValuePropertyMappingStrategy.IGNORE)
        Application updateLoanApplicationFromDto(
                UpdateApplication dto,
                @MappingTarget Application entity
        );

        @BeanMapping(nullValuePropertyMappingStrategy =
                NullValuePropertyMappingStrategy.IGNORE)
        Application updateLoanApplicationFromDto(
                UpdateApplicationCustomerInfo dto,
                @MappingTarget Application entity
        );

        @BeanMapping(nullValuePropertyMappingStrategy =
                NullValuePropertyMappingStrategy.IGNORE)
        @Mapping(target = "loanProduct", ignore = true)
        Application updateLoanApplicationFromDto(
                UpdateApplicationLoanInfo dto,
                @MappingTarget Application entity
        );

        @BeanMapping(nullValuePropertyMappingStrategy =
                NullValuePropertyMappingStrategy.IGNORE)
        Application updateLoanApplicationFromDto(
                UpdateApplicationAssetsInfo dto,
                @MappingTarget Application entity
        );

        @BeanMapping(nullValuePropertyMappingStrategy =
                NullValuePropertyMappingStrategy.IGNORE)
        Application updateLoanApplicationFromDto(
                UpdateApplicationJobInfo dto,
                @MappingTarget Application entity
        );

        @BeanMapping(nullValuePropertyMappingStrategy =
                NullValuePropertyMappingStrategy.IGNORE)
        Application updateLoanApplicationFromDto(
                UpdateApplicationCICInfo dto,
                @MappingTarget Application entity
        );

        @BeanMapping(nullValuePropertyMappingStrategy =
                NullValuePropertyMappingStrategy.IGNORE)
        Application updateLoanApplicationFromDto(
                UpdateApplicationFinanceInfo dto,
                @MappingTarget Application entity
        );

        @BeanMapping(nullValuePropertyMappingStrategy =
                NullValuePropertyMappingStrategy.IGNORE)
        Application updateLoanApplicationFromDto(
                UpdateApplicationRelationshipInfo dto,
                @MappingTarget Application entity
        );
}

