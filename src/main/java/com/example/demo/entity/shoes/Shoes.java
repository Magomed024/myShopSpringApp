package com.example.demo.entity.shoes;

import com.example.demo.entity.products.Products;
import jakarta.persistence.*;

@Entity
@Table(name = "app_shoes")
public class Shoes extends Products {



    @Column(nullable = false)
    private String model;


    @Column(nullable = false)
    private Double size;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ShoesSeason season;

    public Shoes() {
    }

    public Double getSize() {
        return size;
    }

    public void setSize(Double size) {
        this.size = size;
    }


    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }


    public ShoesSeason getSeason() {
        return season;
    }

    public void setSeason(ShoesSeason season) {
        this.season = season;
    }

}
