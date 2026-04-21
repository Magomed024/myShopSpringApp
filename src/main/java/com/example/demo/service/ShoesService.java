package com.example.demo.service;

import com.example.demo.entity.shoes.Shoes;
import com.example.demo.repository.ShoesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShoesService {


    private final ShoesRepository shoesRepository;


    public ShoesService(ShoesRepository shoesRepository) {
        this.shoesRepository = shoesRepository;
    }


    public void removeShoesById(Long id) {
        shoesRepository.deleteById(id);
    }


    public Shoes getShoesById(Long id) {
        return shoesRepository.findById(id).orElseThrow();
    }


    public Shoes getCreateAtShoes(Shoes shoes) {

        return shoesRepository.save(shoes);

    }

    public List<Shoes> getAllShoes() {
        return shoesRepository.findAll();
    }

    public List<Shoes> getAllShoesByPrice(Double price) {
        return shoesRepository.findByPrice(price);
    }


    public List<Shoes> getAllShoesBySize(Double size) {
        return shoesRepository.findBySize(size);
    }


}