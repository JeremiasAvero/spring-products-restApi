package com.jeremiasAvero.ProductsAPIRest.infraestructure.out.spring;

import com.jeremiasAvero.ProductsAPIRest.domain.product.Product;
import com.jeremiasAvero.ProductsAPIRest.domain.product.ProductRepository;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.out.jpa.MysqlProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Repository
public class SpringProductRepository implements ProductRepository {
  private final MysqlProductRepository repo;

    @Override
    public List<Product> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<Product> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Product save(Product product) {
        return repo.save(product);
    }

    @Override
    public Product update(Long id, Product product) {
        // estrategia simple: asegurar el id y guardar
        product.setId(id);
        return repo.save(product);
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
