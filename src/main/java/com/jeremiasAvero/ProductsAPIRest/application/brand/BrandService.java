package com.jeremiasAvero.ProductsAPIRest.application.brand;

import com.jeremiasAvero.ProductsAPIRest.application.brand.exception.BrandNotFoundException;
import com.jeremiasAvero.ProductsAPIRest.application.category.exception.CategoryNotFoundException;
import com.jeremiasAvero.ProductsAPIRest.application.product.exception.ProductNotFoundException;
import com.jeremiasAvero.ProductsAPIRest.domain.brand.Brand;
import com.jeremiasAvero.ProductsAPIRest.domain.brand.BrandRepository;
import com.jeremiasAvero.ProductsAPIRest.domain.category.Category;
import com.jeremiasAvero.ProductsAPIRest.domain.category.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrandService {
    private final BrandRepository repo;


    @Transactional(readOnly = true)
    public List<Brand> findAll(){
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public Brand findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new BrandNotFoundException(id, ""));
    }
    @Transactional(readOnly = true)
    public Brand findByName(String name) {
        return repo.findByName(name)
                .orElseThrow(() -> new BrandNotFoundException(null, name));
    }

    public Brand save(Brand brand){
        return repo.save(brand);
    }

    @Transactional
    public Brand update(Long id, Brand brand) {
        Brand existing = repo.findById(id)
                .orElseThrow(() -> new BrandNotFoundException(id, ""));

        existing.setName(brand.getName());
        return repo.update(id, existing);
    }

    @Transactional
    public void deleteById(Long id) {
        if (repo.findById(id).isEmpty()) {
            throw new BrandNotFoundException(id, "");
        }
        repo.deleteById(id);
    }
}
