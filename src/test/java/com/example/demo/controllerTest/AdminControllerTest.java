package com.example.demo.controllerTest;

import com.example.demo.Jwt.JwtUtil;
import com.example.demo.controller.AdminController;
import com.example.demo.entity.shoes.Shoes;
import com.example.demo.entity.sweater.Sweater;
import com.example.demo.entity.user.User;
import com.example.demo.service.ProductService;
import com.example.demo.service.ShoesService;
import com.example.demo.service.SweaterService;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(AdminController.class)
public class AdminControllerTest {


    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @MockitoBean
    private SweaterService sweaterService;

    @MockitoBean
    private ShoesService shoesService;

    @MockitoBean
    private ProductService productService;

    @MockitoBean
    private JwtUtil jwtUtil;


    @Test
    void shouldCreateShoes() throws Exception {

        Shoes shoes = new Shoes();
        shoes.setId(1L);

        when(shoesService.getCreateAtShoes(any(Shoes.class)))
                .thenReturn(shoes);


        mockMvc.perform(post("/api/admin/shoes/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "model":"nike",
                                    "price":100,
                                    "size":42
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));

    }

    @Test
    void shouldCreateSweater() throws Exception {

        Sweater sweater = new Sweater();
        sweater.setId(1L);

        when(sweaterService.addSweater(any(Sweater.class)))
                .thenReturn(sweater);

        mockMvc.perform(post("/api/admin/sweaters/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                { "price": "200",
                                   "size": "M"
                                   }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }


    @Test
    void shouldGetUserById() throws Exception {

        User user = new User();
        user.setId(1L);

        when(userService.getUserById(1L))
                .thenReturn(Optional.of(user));
        mockMvc.perform(get("/api/admin/ByUsers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }


    @Test
    void shouldDeleteUser() throws Exception {

        User user = new User();
        user.setId(1L);

        when(userService.getUserById(1L))
                .thenReturn(Optional.of(user));

        mockMvc.perform(delete("/api/admin/deleteUserId/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("User с Id: 1 удален"));

    }


}
