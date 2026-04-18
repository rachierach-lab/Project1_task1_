package com.ikeh.firstrestapi.repository;

import com.ikeh.firstrestapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}