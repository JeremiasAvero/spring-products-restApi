package com.jeremiasAvero.ProductsAPIRest.infraestructure.in.mapper;

import com.jeremiasAvero.ProductsAPIRest.domain.brand.Brand;
import com.jeremiasAvero.ProductsAPIRest.domain.category.Category;
import com.jeremiasAvero.ProductsAPIRest.domain.product.Product;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.brand.BrandResponseDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.brand.CreateBrandRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.brand.UpdateBrandRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.product.CreateProductRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.product.ProductResponseDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.product.UpdateProductRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

@Component
public class BrandWebMapper {

    public BrandResponseDto toResponseDto(Brand b) {
        if (b == null) return null;
        BrandResponseDto dto = new BrandResponseDto();
        dto.setId(b.getId());
        dto.setName(b.getName());

        return dto;
    }

    public List<BrandResponseDto> toResponseList(Collection<Brand> brands){
        return brands == null ? List.of()
                : brands.stream().filter(Objects::nonNull).map(this::toResponseDto).toList();
    }

    // Domain Page -> DTO Page
    public Page<BrandResponseDto> toResponsePage(Page<Brand> page) {
        return page.map(this::toResponseDto);
    }

    public Brand toEntity(CreateBrandRequestDto req){
        Brand b = new Brand();
        b.setName(req.getName());
        return b;
    }

    public void updateEntity(Brand target,
                             UpdateBrandRequestDto req
                             ) {
        if (target == null || req == null) return;
        target.setName(req.getName());
    }
}
