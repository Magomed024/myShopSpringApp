package com.example.demo.controller;

import com.example.demo.entity.shoes.Shoes;
import com.example.demo.service.ShoesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shoes")
public class ShoesController {

    private final ShoesService shoesService;

    public ShoesController(ShoesService shoesService) {
        this.shoesService = shoesService;
    }



    @GetMapping
    public List<Shoes> allShoes() {
        return shoesService.getAllShoes();
    }


    @GetMapping("/ByPrice/{price}")
    public List<Shoes> allShoesByPrice(@PathVariable Double price) {

        return shoesService.getAllShoesByPrice(price);

    }

    @GetMapping("/BySize/{size}")
    public List<Shoes> allShoesBySize(@PathVariable Double size) {
        return shoesService.getAllShoesBySize(size);
    }


}
