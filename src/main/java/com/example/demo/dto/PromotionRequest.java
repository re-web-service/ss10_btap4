package com.example.demo.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PromotionRequest {

    private String code;

    @Min(value = 1, message = "Discount phải >= 1")
    @Max(value = 100, message = "Discount phải <= 100")
    private Integer discountPercent;

    private Boolean isActive;
}

