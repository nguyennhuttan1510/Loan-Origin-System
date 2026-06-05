package com.example.Loan.loan.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;


@Data
public class UpdateApplicationAssetsInfo {
    @DecimalMin(value = "0.00", message = "Tổng giá trị tài sản không được âm")
    @Digits(integer = 15, fraction = 2, message = "Tổng giá trị tài sản không hợp lệ")
    private BigDecimal totalAssets;

    @DecimalMin(value = "0.00", message = "Tài sản động sản không được âm")
    @Digits(integer = 15, fraction = 2, message = "Tài sản động sản không hợp lệ")
    private BigDecimal movableAssets;

    @DecimalMin(value = "0.00", message = "Tiền gửi không được âm")
    @Digits(integer = 15, fraction = 2, message = "Tiền gửi không hợp lệ")
    private BigDecimal depositAssets;

    @Size(max = 10000, message = "Chi tiết tài sản tối đa 10000 ký tự")
    private String assetsDetails;

    @NotNull(message = "Thông tin tài sản thế chấp không được để trống")
    private Boolean hasCollateral;

    @Size(max = 10000, message = "Mô tả tài sản thế chấp tối đa 10000 ký tự")
    private String collateralDescription;

    @DecimalMin(value = "0.00", message = "Giá trị tài sản thế chấp không được âm")
    @Digits(integer = 15, fraction = 2, message = "Giá trị tài sản thế chấp không hợp lệ")
    private BigDecimal estimatedCollateralValue;

    // Custom validation
    @AssertTrue(message = "Nếu có tài sản thế chấp, phải cung cấp mô tả và giá trị")
    public boolean isCollateralComplete() {
        if (Boolean.TRUE.equals(hasCollateral)) {
            return collateralDescription != null &&
                    !collateralDescription.trim().isEmpty() &&
                    estimatedCollateralValue != null &&
                    estimatedCollateralValue.compareTo(BigDecimal.ZERO) > 0;
        }
        return true;
    }

    @AssertTrue(message = "Giá trị tài sản thế chấp không được vượt quá tổng tài sản")
    public boolean isCollateralValueValid() {
        if (totalAssets != null && estimatedCollateralValue != null &&
                totalAssets.compareTo(BigDecimal.ZERO) > 0 &&
                estimatedCollateralValue.compareTo(BigDecimal.ZERO) > 0) {
            return estimatedCollateralValue.compareTo(totalAssets) <= 0;
        }
        return true;
    }
}
