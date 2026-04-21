package com.example.demo.order;

import com.example.demo.entity.products.Products;
import jakarta.persistence.*;

@Entity
@Table(name = "app_orderItems")
public class OrderItems {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private int quantity;



    @OneToOne
    @JoinColumn(name = "products_id",nullable = false)
    private Products productsId;


    public OrderItems() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Products getProductsId() {
        return productsId;
    }

    public void setProductsId(Products productsId) {
        this.productsId = productsId;
    }
}
