package com.example.demo.service;

import com.example.demo.order.OrderItems;
import com.example.demo.repository.OrderItemsRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderItemsService {


    private final OrderItemsRepository orderItemsRepository;


    public OrderItemsService(OrderItemsRepository orderItemsRepository) {
        this.orderItemsRepository = orderItemsRepository;
    }


    public OrderItems getAddOrderItems(OrderItems orderItems) {

        return orderItemsRepository.save(orderItems);
    }
}
