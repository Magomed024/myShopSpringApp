package com.example.demo.entity.sweater;

import com.example.demo.entity.products.Products;
import jakarta.persistence.*;

@Entity
@Table(name = "app_Sweaters")
public class Sweater extends Products {


    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private SweaterSize size;


    public Sweater() {
    }


    public SweaterSize getSize() {
        return size;
    }

    public void setSize(SweaterSize size) {
        this.size = size;
    }


}
