package com.jeremiasAvero.ProductsAPIRest.domain.brand;

import java.util.List;
import java.util.Optional;

public interface BrandRepository {
    List<Brand> findAll();
    Optional<Brand> findById(Long id);
    Optional<Brand> findByName(String name);
    Brand save(Brand brand);
    Brand update(Long id, Brand brand);
    void deleteById(Long id);
}
