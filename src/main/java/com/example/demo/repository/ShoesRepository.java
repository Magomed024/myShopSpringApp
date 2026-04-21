package com.example.demo.repository;

import com.example.demo.entity.shoes.Shoes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShoesRepository extends JpaRepository<Shoes,Long> {

    List<Shoes> findByPrice(Double price);

    void deleteById(Long id);

    List<Shoes> findBySize(Double size);

    List<Shoes> findByModel(String model);

    Optional<Shoes> findById(Long id);
}
