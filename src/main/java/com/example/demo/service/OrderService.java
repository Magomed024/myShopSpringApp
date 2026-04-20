package com.example.demo.service;

import com.example.demo.order.Order;
import com.example.demo.repository.OrdersRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {


    private final OrdersRepository ordersRepository;


    public OrderService(OrdersRepository ordersRepository) {
        this.ordersRepository = ordersRepository;
    }


    public void addOrder(Order order) {
        ordersRepository.save(order);
    }

}
