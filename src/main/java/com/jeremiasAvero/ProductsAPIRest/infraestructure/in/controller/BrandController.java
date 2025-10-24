package com.jeremiasAvero.ProductsAPIRest.infraestructure.in.controller;

import com.jeremiasAvero.ProductsAPIRest.application.brand.BrandService;
import com.jeremiasAvero.ProductsAPIRest.application.category.CategoryService;
import com.jeremiasAvero.ProductsAPIRest.application.product.ProductService;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.brand.BrandResponseDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.brand.CreateBrandRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.brand.UpdateBrandRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.category.CategoryResponseDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.product.CreateProductRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.product.ProductResponseDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.product.UpdateProductRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.mapper.BrandWebMapper;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.mapper.ProductWebMapper;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/brands")
@AllArgsConstructor
public class BrandController {
    private final BrandService brandService;
    private final BrandWebMapper mapper;

    @GetMapping
    public ResponseEntity<List<BrandResponseDto >> findAll(){
        var brands= brandService.findAll();
        if (brands.isEmpty()) return ResponseEntity.noContent().build();
        BrandResponseDto dto = new BrandResponseDto();
        return ResponseEntity.ok(mapper.toResponseList(brands));
    }

    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody CreateBrandRequestDto req){
//        var existing = brandService.findByName(req.getName());
//        if(existing != null) {
//            return  ResponseEntity.status(HttpStatus.CONFLICT).body(new Error("BRAND_ALREADY_EXISTS"));
//        }
        var entity = mapper.toEntity(req);
        var saved = brandService.save(entity);
        return ResponseEntity.status(201).body(mapper.toResponseDto(saved));
    }
    @PutMapping("/{id}")
    public ResponseEntity<BrandResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateBrandRequestDto req) {
        var existing = brandService.findById(id); // o 404 si no existe

        mapper.updateEntity(existing, req);
        var saved = brandService.save(existing);
        return ResponseEntity.ok(mapper.toResponseDto(saved));
    }
}
