package com.ecommerce.demo.product.service;

import java.util.List;
import java.util.UUID;

import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.demo.product.dto.CreateProductRequest;
import com.ecommerce.demo.product.dto.ProductResponse;

public interface IProductService {

    ProductResponse create(CreateProductRequest request, MultipartFile file);
    
    List<ProductResponse> findAll();

    ProductResponse findById(UUID id);

    void delete(UUID id);
}
