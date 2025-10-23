package com.jeremiasAvero.ProductsAPIRest.domain.product;

import com.jeremiasAvero.ProductsAPIRest.domain.brand.Brand;
import com.jeremiasAvero.ProductsAPIRest.domain.category.Category;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name= "name", unique = true,nullable = false, length = 200)
    private String name;
    @Column(name = "description", length = 1000)
    private String description;
    @Column(name = "stock", nullable = false)
    private Integer stock;
    @Column(name = "price", nullable = false, precision = 15, scale = 2)
    private BigDecimal price;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "caregory_id", nullable = false,
    foreignKey = @ForeignKey(name = "fk_product_category"))
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "brand_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_product_brand"))
    private Brand brand;
    }
