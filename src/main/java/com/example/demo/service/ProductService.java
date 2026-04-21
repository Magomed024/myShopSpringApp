package com.example.demo.service;

import com.example.demo.entity.products.Products;
import com.example.demo.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {


    private final ProductRepository productRepository;


    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    public Optional<Products> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public void removeProductById(Long id) {
        productRepository.deleteById(id);
    }

    @Transactional
    public void deleteOutOfStock() {
        productRepository.deleteOutOfStock();
    }

    @Transactional
    public void ServiceDecreaseQuantity(Long id, int amount) {
        productRepository.decreaseQuantity(id, amount);
    }

}
