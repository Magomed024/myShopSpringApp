package com.example.demo.service;

import com.example.demo.dto.LoginDto;
import com.example.demo.dto.UserDto;
import com.example.demo.dto.UserMapper;
import com.example.demo.entity.user.User;
import com.example.demo.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {


    private final UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public UserDto registerServiceUser(User user) {

        userRepository.save(user);
        return UserMapper.ToDto(user);
    }

    public Optional<User> loginServiceUser(LoginDto loginDto) {
        return userRepository.findByName(loginDto.getName());
    }

    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> getUsersByName(String name) {
        return userRepository.findByName(name);
    }

    public void removeUser(Long id) {
         userRepository.deleteById(id);
    }
}
