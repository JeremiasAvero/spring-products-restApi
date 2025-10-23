package com.jeremiasAvero.ProductsAPIRest.application.product;

import com.jeremiasAvero.ProductsAPIRest.application.product.exception.ProductNotFoundException;
import com.jeremiasAvero.ProductsAPIRest.domain.product.Product;
import com.jeremiasAvero.ProductsAPIRest.domain.product.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repo;

    @Transactional(readOnly = true)
    public List<Product> findAll(){
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public Product findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product save(Product product){
        return repo.save(product);
    }

    @Transactional
    public Product update(Long id, Product product) {
        Product existing = repo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));


        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setStock(product.getStock());
        existing.setPrice(product.getPrice());
        existing.setCategory(product.getCategory());
        existing.setBrand(product.getBrand());

        return repo.update(id, existing);
    }

    @Transactional
    public void deleteById(Long id) {
        if (repo.findById(id).isEmpty()) {
            throw new ProductNotFoundException(id);
        }
        repo.deleteById(id);
    }

}
