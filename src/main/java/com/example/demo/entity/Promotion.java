package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;

    @Min(value = 1, message = "Discount phải từ 1%")
    @Max(value = 100, message = "Discount không vượt quá 100%")
    private Integer discountPercent;

    private Boolean isActive;
}

