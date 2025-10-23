package com.jeremiasAvero.ProductsAPIRest.domain.category;

import com.jeremiasAvero.ProductsAPIRest.domain.product.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categories")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name", unique = true, nullable = false, length = 150)
    private String name;

    @OneToMany(mappedBy = "category")
    private List<Product> product = new ArrayList<>();
}
