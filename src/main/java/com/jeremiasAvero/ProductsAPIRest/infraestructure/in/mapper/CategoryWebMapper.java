package com.jeremiasAvero.ProductsAPIRest.infraestructure.in.mapper;

import com.jeremiasAvero.ProductsAPIRest.domain.brand.Brand;
import com.jeremiasAvero.ProductsAPIRest.domain.category.Category;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.brand.BrandResponseDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.brand.CreateBrandRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.category.CategoryResponseDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.category.CreateCategoryRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.category.UpdateCategoryRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.product.UpdateProductRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

@Component
public class CategoryWebMapper {

    public CategoryResponseDto toResponseDto(Category c) {
        CategoryResponseDto dto = new CategoryResponseDto();
        dto.setId(c.getId());
        dto.setName(c.getName());
        return dto;
    }

    public List<CategoryResponseDto> toResponseList(Collection<Category> categories) {
        return categories == null ? List.of()
                : categories.stream().filter(Objects::nonNull).map(this::toResponseDto).toList();
    }

    // Domain Page -> DTO Page
    public Page<CategoryResponseDto> toResponsePage(Page<Category> page) {
        return page.map(this::toResponseDto);
    }

    public Category toEntity(CreateCategoryRequestDto req) {
        Category c = new Category();
        c.setName(req.getName());
        return c;
    }

    public void updateEntity(Category target,
                             UpdateCategoryRequestDto req
    ) {
        if (target == null || req == null) return;
        target.setName(req.getName());

    }
}