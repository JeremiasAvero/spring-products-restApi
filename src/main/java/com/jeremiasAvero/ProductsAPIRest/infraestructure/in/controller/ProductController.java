package com.jeremiasAvero.ProductsAPIRest.infraestructure.in.controller;

import com.jeremiasAvero.ProductsAPIRest.application.brand.BrandService;
import com.jeremiasAvero.ProductsAPIRest.application.category.CategoryService;
import com.jeremiasAvero.ProductsAPIRest.application.product.ProductService;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.product.CreateProductRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.product.ProductResponseDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.dto.product.UpdateProductRequestDto;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.in.mapper.ProductWebMapper;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/products")
@AllArgsConstructor
public class ProductController {
    private final ProductService productService;
    private final CategoryService categoryService;
    private final BrandService brandService;
    private final ProductWebMapper mapper;

    @GetMapping
    public ResponseEntity<List<ProductResponseDto >> findAll(){
        var products = productService.findAll();
        if (products.isEmpty()) return ResponseEntity.noContent().build();
        ProductResponseDto dto = new ProductResponseDto();
        return ResponseEntity.ok(mapper.toResponseList(products));
    }

    @PostMapping
    public ResponseEntity<ProductResponseDto> create(@Valid @RequestBody CreateProductRequestDto req){
        var category = categoryService.findById(Long.valueOf(req.getCategoryId()));
        var brand = brandService.findById(Long.valueOf(req.getBrandId()));

        var productEntity = mapper.toEntity(req, category, brand);
        var productSaved = productService.save(productEntity);
        return ResponseEntity.status(201).body(mapper.toResponseDto(productSaved));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDto> update(@PathVariable Long id,
                                                     @Valid @RequestBody UpdateProductRequestDto req) {
        var existing = productService.findById(id); // o 404 si no existe
        var category = categoryService.findById(req.getCategoryId());
        var brand = brandService.findById(req.getBrandId());

        mapper.updateEntity(existing, req, category, brand);
        var saved = productService.save(existing);
        return ResponseEntity.ok(mapper.toResponseDto(saved));
    }
}
