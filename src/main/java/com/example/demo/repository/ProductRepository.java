package com.example.demo.repository;

import com.example.demo.entity.products.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface ProductRepository extends JpaRepository<Products,Long> {

    Optional<Products> findById(Long id);

    void deleteById(Long id);
}
