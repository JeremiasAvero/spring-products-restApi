package com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.category;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter @Setter
public class CreateCategoryRequestDto {
    @NotBlank @Size(max = 200)
    private String name;

}
