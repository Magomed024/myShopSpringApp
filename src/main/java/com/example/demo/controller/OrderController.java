package com.example.demo.controller;

import com.example.demo.Jwt.MyUserDetails;
import com.example.demo.dto.OrderItemsDto;
import com.example.demo.dto.OrderItemsResponseDto;
import com.example.demo.entity.products.Products;
import com.example.demo.entity.user.User;
import com.example.demo.order.Order;
import com.example.demo.order.OrderItems;
import com.example.demo.service.OrderItemsService;
import com.example.demo.service.OrderService;
import com.example.demo.service.ProductService;
import com.example.demo.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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
    public OrderItemsResponseDto createOrderItems(@RequestBody OrderItemsDto orderItemsDto) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        MyUserDetails user = (MyUserDetails) authentication.getPrincipal();

        Long id = user.getId();
        System.out.println("ID = " + id);

        User user1 = userService.getUserById(id).orElseThrow();

        Products products = productService.getProductById(orderItemsDto.getProductsId()).orElseThrow();
        OrderItems orderItems = new OrderItems();
        orderItems.setProductsId(products);
        orderItems.setQuantity(orderItemsDto.getQuantity());

        OrderItems orderItems1 = orderItemsService.getAddOrderItems(orderItems);

        Order order = new Order();
        order.setUserId(user1);
        order.setOrderItemsId(orderItems1);
        orderService.addOrder(order);

        OrderItemsResponseDto orderItemsResponseDto = new OrderItemsResponseDto();
        orderItemsResponseDto.setId(orderItems.getId());
        orderItemsResponseDto.setQuantity(orderItems1.getQuantity());
        orderItemsResponseDto.setProducts_Id(orderItems1.getProductsId().getId());
        return orderItemsResponseDto;
    }

}
