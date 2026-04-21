package com.example.demo.controller;


import com.example.demo.Jwt.JwtUtil;
import com.example.demo.entity.products.Products;
import com.example.demo.entity.shoes.Shoes;
import com.example.demo.entity.sweater.Sweater;
import com.example.demo.entity.user.User;
import com.example.demo.service.ProductService;
import com.example.demo.service.ShoesService;
import com.example.demo.service.SweaterService;
import com.example.demo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/admin")
public class AdminController {


    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final SweaterService service;
    private final ShoesService shoesService;
    private final ProductService productService;

    public AdminController(UserService userService,
                           JwtUtil jwtUtil,
                           SweaterService service,
                           ShoesService shoesService, ShoesService shoesService1, ProductService productService) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
        this.service = service;
        this.shoesService = shoesService1;
        this.productService = productService;
    }


    @PostMapping("/shoes/add")
    public Shoes createdShoes(@RequestBody Shoes shoes) {

        Shoes shoes1 = new Shoes();
        shoes1.setModel(shoes.getModel());
        shoes1.setSeason(shoes.getSeason());
        shoes1.setSize(shoes.getSize());
        shoes1.setProductType(shoes.getProductType());
        shoes1.setPrice(shoes.getPrice());
        shoes1.setQuantity(shoes.getQuantity());
        shoes1.setProductColor(shoes.getProductColor());
        return shoesService.getCreateAtShoes(shoes1);

    }

    @PostMapping("/sweaters/add")
    public Sweater addSweater(@RequestBody Sweater sweater) {

        Sweater sweater1 = new Sweater();
        sweater1.setSize(sweater.getSize());
        sweater1.setQuantity(sweater.getQuantity());
        sweater1.setPrice(sweater.getPrice());
        sweater1.setProductType(sweater.getProductType());
        sweater1.setProductColor(sweater.getProductColor());

        return service.addSweater(sweater1);
    }


    @GetMapping("/allUsers")
    public ResponseEntity<List<User>> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/ByUsers/{id}")
    public User getUsersById(@PathVariable Long id) {

        return userService.getUserById(id).orElseThrow();

    }

    @GetMapping("/UserByName/{name}")
    public ResponseEntity<Optional<User>> getUsersByName(@PathVariable String name) {
        return ResponseEntity.ok(userService.getUsersByName(name));
    }

    @DeleteMapping("/deleteUserId/{id}")
    public String removeUser(@PathVariable Long id) {

        try {
            userService.getUserById(id).orElseThrow();
            userService.removeUser(id);
        } catch (Exception ex) {
            throw new RuntimeException("Пользователя с таким id нету");
        }

        return "User с Id: " + id + " удален";

    }


    @PostMapping("/sweaters/{id}")
    public ResponseEntity<Optional<Sweater>> sweaterById(@PathVariable Long id) {

        return ResponseEntity.ok(service.sweaterById(id));
    }


    @DeleteMapping("/product/delete/{id}")
    public String removeProductById(@PathVariable Long id) {

        try {
            Products products = productService.getProductById(id).orElseThrow();
            productService.removeProductById(id);
        } catch (Exception ex) {
            throw new RuntimeException("Продукта с таким id: " + id + " не существует");
        }

        return "Продукт с id: " + id + " успешно удален";
    }

    @Scheduled(fixedRate = 60000)
    public void cleanup() {
        productService.deleteOutOfStock();
    }


}
