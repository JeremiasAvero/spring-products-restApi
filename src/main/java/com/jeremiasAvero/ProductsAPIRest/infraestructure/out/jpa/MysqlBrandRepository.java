package com.jeremiasAvero.ProductsAPIRest.infraestructure.out.jpa;

import com.jeremiasAvero.ProductsAPIRest.domain.brand.Brand;
import com.jeremiasAvero.ProductsAPIRest.domain.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MysqlBrandRepository extends JpaRepository<Brand, Long> {
}
