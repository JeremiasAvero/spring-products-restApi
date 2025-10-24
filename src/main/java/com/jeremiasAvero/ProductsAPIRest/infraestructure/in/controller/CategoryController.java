package com.jeremiasAvero.ProductsAPIRest.infraestructure.in.controller;

import com.jeremiasAvero.ProductsAPIRest.application.brand.BrandService;
import com.jeremiasAvero.ProductsAPIRest.application.category.CategoryService;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.brand.BrandResponseDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.brand.CreateBrandRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.brand.UpdateBrandRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.category.CategoryResponseDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.category.CreateCategoryRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.category.UpdateCategoryRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.mapper.BrandWebMapper;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.mapper.CategoryWebMapper;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/categories")
@AllArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    private final CategoryWebMapper mapper;

    @GetMapping
    public ResponseEntity<List<CategoryResponseDto>> findAll(){
        var categories= categoryService.findAll();
        if (categories.isEmpty()) return ResponseEntity.noContent().build();
        CategoryResponseDto dto = new CategoryResponseDto();
        return ResponseEntity.ok(mapper.toResponseList(categories));
    }

    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody CreateCategoryRequestDto req){
        var entity = mapper.toEntity(req);
        var saved = categoryService.save(entity);
        return ResponseEntity.status(201).body(mapper.toResponseDto(saved));
    }
    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateCategoryRequestDto req) {
        var existing = categoryService.findById(id); // o 404 si no existe

        mapper.updateEntity(existing, req);
        var saved = categoryService.save(existing);
        return ResponseEntity.ok(mapper.toResponseDto(saved));
    }
}
