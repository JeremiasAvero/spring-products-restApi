package com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.brand;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class UpdateBrandRequestDto {
    @NotBlank
    @Size(max = 200)
    private String name;

}
