package com.example.demo.serviceTest;

import com.example.demo.Jwt.MyUserDetails;
import com.example.demo.entity.products.Products;
import com.example.demo.entity.shoes.Shoes;
import com.example.demo.entity.user.User;
import com.example.demo.order.Order;
import com.example.demo.order.OrderItems;
import com.example.demo.repository.OrdersRepository;
import com.example.demo.service.OrderItemsService;
import com.example.demo.service.OrderService;
import com.example.demo.service.ProductService;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {


    @Mock
    private ProductService productService;

    @Mock
    private UserService userService;

    @Mock
    private OrderItemsService orderItemsService;

    @Mock
    private OrdersRepository ordersRepository;

    @InjectMocks
    private OrderService orderService;


    @Test
    void shouldCreateOrderSuccessfully() {

        SecurityContext context = SecurityContextHolder.createEmptyContext();

        Authentication auth = mock(Authentication.class);
        MyUserDetails userDetails = mock(MyUserDetails.class);

        when(userDetails.getId()).thenReturn(1L);
        when(auth.getPrincipal()).thenReturn(userDetails);

        context.setAuthentication(auth);
        SecurityContextHolder.setContext(context);

        User user = new User();
        user.setId(1L);

        Products product = new Shoes();
        product.setId(1L);
        product.setQuantity(10);

        OrderItems savedOrderItems = new OrderItems();
        savedOrderItems.setProductsId(product);
        savedOrderItems.setQuantity(2);

        when(userService.getUserById(any()))
                .thenReturn(Optional.of(user));

        when(productService.getProductById(1L))
                .thenReturn(Optional.of(product));

        when(orderItemsService.getAddOrderItems(any()))
                .thenReturn(savedOrderItems);

        OrderItems result = orderService.createOrder(1L, 2);

        assertNotNull(result);
        assertEquals(2, result.getQuantity());

        verify(productService).ServiceDecreaseQuantity(1L, 2);
        verify(ordersRepository).save(any(Order.class));

    }

    @Test
    void shouldFailIfProductNotFound() {

        User user = new User();
        user.setId(1L);

        when(userService.getUserById(any()))
                .thenReturn(Optional.of(user));

        when(productService.getProductById(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> orderService.createOrder(1L, 2));

    }


    @Test
    void shouldFailIfNotEnoughQuantity() {

        User user = new User();
        user.setId(1L);

        Products product = new Shoes();
        product.setQuantity(1);
        product.setId(1L);

        when(userService.getUserById(any()))
                .thenReturn(Optional.of(user));

        when(productService.getProductById(1L))
                .thenReturn(Optional.of(product));

        assertThrows(RuntimeException.class,
                () -> orderService.createOrder(1L, 5));


    }


}
