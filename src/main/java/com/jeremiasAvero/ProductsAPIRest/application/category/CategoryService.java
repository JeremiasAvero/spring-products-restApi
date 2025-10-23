package com.jeremiasAvero.ProductsAPIRest.application.category;

import com.jeremiasAvero.ProductsAPIRest.application.category.exception.CategoryNotFoundException;
import com.jeremiasAvero.ProductsAPIRest.application.product.exception.ProductNotFoundException;
import com.jeremiasAvero.ProductsAPIRest.domain.category.Category;
import com.jeremiasAvero.ProductsAPIRest.domain.category.CategoryRepository;
import com.jeremiasAvero.ProductsAPIRest.domain.product.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository repo;


    @Transactional(readOnly = true)
    public List<Category> findAll(){
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public Category findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
    }

    public Category save(Category category){
        return repo.save(category);
    }

    @Transactional
    public Category update(Long id, Category category) {
        Category existing = repo.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));

        existing.setName(category.getName());
        return repo.update(id, existing);
    }

    @Transactional
    public void deleteById(Long id) {
        if (repo.findById(id).isEmpty()) {
            throw new CategoryNotFoundException(id);
        }
        repo.deleteById(id);
    }
}
