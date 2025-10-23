package com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.category;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class UpdateCategoryRequestDto {
    @NotBlank
    @Size(max = 200)
    private String name;

    @Size(max = 1000)
    private String description;

    @NotNull
    @PositiveOrZero
    private Integer stock;

    @NotNull
    @DecimalMin(value = "0.00", inclusive = true)
    @Digits(integer = 13, fraction = 2)
    private BigDecimal price;

    @NotNull
    private Long categoryId;

    @NotNull
    private Long brandId;
}
