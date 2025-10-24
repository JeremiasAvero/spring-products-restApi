package com.jeremiasAvero.ProductsAPIRest.infraestructure.out.spring;

import com.jeremiasAvero.ProductsAPIRest.domain.brand.Brand;
import com.jeremiasAvero.ProductsAPIRest.domain.brand.BrandRepository;
import com.jeremiasAvero.ProductsAPIRest.domain.category.Category;
import com.jeremiasAvero.ProductsAPIRest.domain.category.CategoryRepository;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.out.jpa.MysqlBrandRepository;
import com.jeremiasAvero.ProductsAPIRest.infraestructure.out.jpa.MysqlCategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Repository
public class SpringBrandRepository implements BrandRepository {
  private final MysqlBrandRepository repo;

    @Override
    public List<Brand> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<Brand> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Brand save(Brand brand) {
        return repo.save(brand);
    }

    @Override
    public Brand update(Long id, Brand brand) {
        brand.setId(id);
        return repo.save(brand);
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }

	@Override
	public Optional<Brand> findByName(String name) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}
}
