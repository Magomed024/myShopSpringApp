package com.example.demo.dto;

public class OrderItemsResponseDto {

    private Long id;

    private int quantity;

    private Long products_Id;

    public OrderItemsResponseDto() {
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

    public Long getProducts_Id() {
        return products_Id;
    }

    public void setProducts_Id(Long products_Id) {
        this.products_Id = products_Id;
    }
}
