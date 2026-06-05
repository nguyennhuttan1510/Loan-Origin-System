package com.example.Loan.loan.mapper;

import com.example.Loan.loan.dto.UnderwritingDetailResponse;
import com.example.Loan.loan.dto.UnderwritingListItemResponse;
import com.example.Loan.loan.model.Application;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UnderwritingMapper {

    UnderwritingListItemResponse toListItem(Application application);

    UnderwritingDetailResponse toDetail(Application application);
}
