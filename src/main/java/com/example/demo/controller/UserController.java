package com.example.demo.controller;

import com.example.demo.Jwt.JwtUtil;
import com.example.demo.Jwt.MyUserDetails;
import com.example.demo.dto.LoginDto;
import com.example.demo.dto.UserDto;
import com.example.demo.entity.user.User;
import com.example.demo.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {


    private final UserService userService;
    private final JwtUtil jwtUtil;

    public UserController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }


    @GetMapping("/Me")
    public User MyInfo() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        MyUserDetails user = (MyUserDetails) authentication.getPrincipal();

        Long id = user.getId();
        return userService.getUserById(id).orElseThrow();

    }

    @PostMapping("/register")
    public UserDto registerUser(@RequestBody User user) {

        return userService.registerServiceUser(user);

    }

    @PostMapping("/login")
    public String login(@RequestBody LoginDto loginDto) {

        userService.loginServiceUser(loginDto).orElseThrow();

        return jwtUtil.generateToken(loginDto.getName());

    }
}
