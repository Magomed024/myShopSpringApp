package com.example.demo.service;

import com.example.demo.entity.Products;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {


    private final ProductRepository productRepository;


    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    public Optional<Products> getProductById(Long id) {
      return   productRepository.findById(id);
    }

}
