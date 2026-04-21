package com.example.demo.repository;

import com.example.demo.entity.products.Products;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface ProductRepository extends JpaRepository<Products, Long> {

    Optional<Products> findById(Long id);

    void deleteById(Long id);

    @Modifying
    @Query("DELETE FROM Products p WHERE p.quantity < 1")
    void deleteOutOfStock();


    @Modifying
    @Query("UPDATE Products p SET p.quantity = p.quantity - :amount WHERE p.id = :id")
    @Transactional
    void decreaseQuantity(Long id,int amount);
}
