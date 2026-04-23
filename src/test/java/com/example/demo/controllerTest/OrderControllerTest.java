package com.example.demo.controllerTest;

import com.example.demo.controller.OrderController;
import com.example.demo.order.OrderItems;
import com.example.demo.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
public class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @Test
    void shouldCreateOrder() throws Exception {

        OrderItems orderItems = new OrderItems();
        orderItems.setId(1L);

        when(orderService.createOrder(anyLong(),anyInt()))
                .thenReturn(orderItems);

        mockMvc.perform(post("/api/orderItems/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "productsId": 1,
                            "quantity": 2
                        }
                        """))
                .andExpect(status().isOk());

    }

}
