package com.example.demo.service;

import com.example.demo.entity.products.Products;
import com.example.demo.entity.user.User;
import com.example.demo.entity.user.UserAuth;
import com.example.demo.order.Order;
import com.example.demo.order.OrderItems;
import com.example.demo.repository.OrdersRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderService {


    private final OrderItemsService orderItemsService;
    private final UserService userService;
    private final ProductService productService;
    private final OrdersRepository ordersRepository;

    public OrderService(OrderItemsService orderItemsService, UserService userService, ProductService productService, OrdersRepository ordersRepository) {
        this.orderItemsService = orderItemsService;
        this.userService = userService;
        this.productService = productService;
        this.ordersRepository = ordersRepository;
    }


    @Transactional
    public OrderItems createOrder(Long productId, int quantity) {

        Long userId = UserAuth.getUserAuthenticated();

        User user = userService.getUserById(userId).orElseThrow();

        Products product = productService.getProductById(productId).orElseThrow();

        if (product.getQuantity() < quantity) {
            throw new RuntimeException("Недостаточно товара");
        }

        OrderItems orderItems = new OrderItems();
        orderItems.setQuantity(quantity);
        orderItems.setProductsId(product);

        OrderItems saved = orderItemsService.getAddOrderItems(orderItems);

        productService.ServiceDecreaseQuantity(productId, quantity);

        BigDecimal amount = BigDecimal.valueOf(product.getPrice() * product.getQuantity());

        Order order = new Order();
        order.setOrderItemsId(saved);
        order.setUserId(user);
        order.setAmount(amount);
        ordersRepository.save(order);

        return saved;

    }

}
