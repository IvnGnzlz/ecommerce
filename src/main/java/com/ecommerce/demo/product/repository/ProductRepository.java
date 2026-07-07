package com.ecommerce.demo.product.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.demo.product.entity.Product;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    
    List<Product> findByActiveTrue();
}
