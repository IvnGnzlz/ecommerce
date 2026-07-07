package com.ecommerce.demo.product.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.demo.product.dto.CreateProductRequest;
import com.ecommerce.demo.product.dto.ProductResponse;
import com.ecommerce.demo.product.entity.Product;
import com.ecommerce.demo.product.exception.ProductNotFoundException;
import com.ecommerce.demo.product.repository.ProductRepository;
import com.ecommerce.demo.storage.service.StorageService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {

    
    private final ProductRepository repository;
    private final StorageService storage;

    @Override
    public ProductResponse create(CreateProductRequest request, MultipartFile file) {

        String fileKey = storage.upload(file);
        
        Product product = Product.builder()
        .name(request.getName())
        .description(request.getDescription())
        .price(request.getPrice())
        .currency(request.getCurrency())
        .fileKey(fileKey)
        .build();
        
        return map(repository.save(product));
    }

    @Override
    public List<ProductResponse> findAll() {
        
        return repository
                .findByActiveTrue()
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public ProductResponse findById(UUID id) {
        
        Product product = repository
                            .findById(id)
                            .orElseThrow(
                                () -> new ProductNotFoundException(id)
                );

        return map(product);
    }

    @Override
    public void delete(UUID id) {
        
        Product product =
                repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        product.setActive(false);
        repository.save(product);

    }


    private ProductResponse map(Product p) {

        return ProductResponse.builder()
        .id(p.getId())
        .name(p.getName())
        .description(p.getDescription())
        .price(p.getPrice())
        .currency(p.getCurrency())
        .fileKey(p.getFileKey())
        .active(p.getActive())
        .build();
    }
    
}
