package com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.category;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter @Setter
public class CategoryResponseDto {
    private Long id;
    private String name;
    private String description;
    private Integer stock;
    private BigDecimal price;

    private IdName category;
    private IdName brand;

    @Getter @Setter
    public static class IdName {
        private Long id;
        private String name;

        public IdName() {}
        public IdName(Long id, String name) { this.id = id; this.name = name; }

    }
}
