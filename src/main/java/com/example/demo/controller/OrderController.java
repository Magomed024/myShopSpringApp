package com.example.demo.controller;


import com.example.demo.dto.OrderItemsDto;
import com.example.demo.order.OrderItems;
import com.example.demo.service.OrderService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/orderItems")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/add")
    public OrderItems createOrderItems(@RequestBody OrderItemsDto orderItemsDto) {

        return orderService.createOrder(
                orderItemsDto.getProductsId(),
                orderItemsDto.getQuantity()
        );
    }


}
