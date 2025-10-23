package com.jeremiasAvero.ProductsAPIRest.infraestructure.in.mapper;

import com.jeremiasAvero.ProductsAPIRest.domain.brand.Brand;
import com.jeremiasAvero.ProductsAPIRest.domain.category.Category;
import com.jeremiasAvero.ProductsAPIRest.domain.product.Product;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.product.CreateProductRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.product.ProductResponseDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.product.UpdateProductRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

@Component
public class ProductWebMapper {

    public ProductResponseDto toResponseDto(Product p) {
        if (p == null) return null;
        ProductResponseDto dto = new ProductResponseDto();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setDescription(p.getDescription());
        dto.setPrice(p.getPrice());
        dto.setStock(p.getStock());

        Category c = p.getCategory();
        if(c != null){
            dto.setCategory(new ProductResponseDto.IdName(c.getId(),c.getName()));
        }
        Brand b = p.getBrand();
        if(b != null){
            dto.setBrand(new ProductResponseDto.IdName(b.getId(),b.getName()));
        }
        return dto;
    }

    public List<ProductResponseDto> toResponseList(Collection<Product> products){
        return products == null ? List.of()
                : products.stream().filter(Objects::nonNull).map(this::toResponseDto).toList();
    }

    // Domain Page -> DTO Page
    public Page<ProductResponseDto> toResponsePage(Page<Product> page) {
        return page.map(this::toResponseDto);
    }

    public Product toEntity(CreateProductRequestDto req, Category category, Brand brand){
        Product p = new Product();
        p.setName(req.getName());
        p.setDescription(req.getDescription());
        p.setStock(req.getStock());
        p.setPrice(req.getPrice());
        p.setCategory(category);
        p.setBrand(brand);
        return p;
    }

    public void updateEntity(Product target,
                             UpdateProductRequestDto req,
                             Category category,
                             Brand brand) {
        if (target == null || req == null) return;
        target.setName(req.getName());
        target.setDescription(req.getDescription());
        target.setStock(req.getStock());
        target.setPrice(req.getPrice());
        target.setCategory(category);
        target.setBrand(brand);
    }
}
