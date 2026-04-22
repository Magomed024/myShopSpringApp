package com.example.demo.controller;


import com.example.demo.dto.OrderItemsDto;
import com.example.demo.entity.products.Products;
import com.example.demo.entity.user.User;
import com.example.demo.entity.user.UserAuth;
import com.example.demo.order.Order;
import com.example.demo.order.OrderItems;
import com.example.demo.service.OrderItemsService;
import com.example.demo.service.OrderService;
import com.example.demo.service.ProductService;
import com.example.demo.service.UserService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/orderItems")
public class OrderController {


    private final OrderItemsService orderItemsService;
    private final OrderService orderService;
    private final UserService userService;
    private final ProductService productService;

    public OrderController(OrderItemsService orderItemsService, OrderService orderService, UserService userService, ProductService productService) {
        this.orderItemsService = orderItemsService;
        this.orderService = orderService;
        this.userService = userService;
        this.productService = productService;
    }

    @PostMapping("/add")
    public OrderItems createOrderItems(@RequestBody OrderItemsDto orderItemsDto) {


        User user1 = userService.getUserById(UserAuth.getUserAuthenticated()).orElseThrow();

        Products products = productService.getProductById(orderItemsDto.getProductsId()).orElseThrow();
        OrderItems orderItems = new OrderItems();
        orderItems.setProductsId(products);
        orderItems.setQuantity(orderItemsDto.getQuantity());

        if (products.getQuantity() < orderItems.getQuantity()) {
            throw new RuntimeException("Количество тавара меньше: " + orderItems.getQuantity());
        }

        OrderItems orderItems1 = orderItemsService.getAddOrderItems(orderItems);
        productService.ServiceDecreaseQuantity(orderItems1.getProductsId().getId(), orderItems1.getQuantity());

        Order order = new Order();
        order.setUserId(user1);
        order.setOrderItemsId(orderItems1);
        orderService.addOrder(order);


        return orderItems1;
    }

}
