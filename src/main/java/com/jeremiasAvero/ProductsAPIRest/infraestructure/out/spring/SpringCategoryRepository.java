package com.jeremiasAvero.ProductsAPIRest.infraestructure.out.spring;

import com.jeremiasAvero.ProductsAPIRest.domain.category.Category;
import com.jeremiasAvero.ProductsAPIRest.domain.category.CategoryRepository;
import com.jeremiasAvero.ProductsAPIRest.domain.product.Product;
import com.jeremiasAvero.ProductsAPIRest.domain.product.ProductRepository;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.out.jpa.MysqlCategoryRepository;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.out.jpa.MysqlProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Repository
public class SpringCategoryRepository implements CategoryRepository {
  private final MysqlCategoryRepository repo;

    @Override
    public List<Category> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<Category> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Category save(Category category) {
        return repo.save(category);
    }

    @Override
    public Category update(Long id, Category category) {
        category.setId(id);
        return repo.save(category);
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
