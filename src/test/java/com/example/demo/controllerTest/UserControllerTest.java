package com.example.demo.controllerTest;

import com.example.demo.Jwt.JwtUtil;
import com.example.demo.controller.UserController;
import com.example.demo.dto.LoginDto;
import com.example.demo.dto.UserDto;
import com.example.demo.entity.user.User;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @MockitoBean
    private JwtUtil jwtUtil;


    @Test
    void shouldRegisterUser() throws Exception {

        UserDto userDto = new UserDto();
        userDto.setName("test");

        when(userService.registerServiceUser(any(User.class)))
                .thenReturn(userDto);

        mockMvc.perform(post("/api/users/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                        "name": "test",
                        "password": "123"
                        }
                        """)).andExpect(status().isOk());

    }


    @Test
    void shouldLoginAndReturnToken() throws Exception {

        User user = new User();
        user.setName("test");

        when(userService.loginServiceUser(any(LoginDto.class))).thenReturn(Optional.of(user));

        when(jwtUtil.generateToken("test")).thenReturn("jwt-token-123");

        mockMvc.perform(post("/api/users/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                "name": "test",
                                "password": "123"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(content().string("jwt-token-123"));


    }


}
