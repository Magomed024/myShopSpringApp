package com.example.demo.serviceTest;


import com.example.demo.dto.UserDto;
import com.example.demo.entity.user.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {


    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;


    @Test
    void shouldRegisterUser() {

        User user = new User();
        user.setName("test");

        when(userRepository.save(user)).thenReturn(user);

        UserDto result = userService.registerServiceUser(user);

        assertNotNull(result);
        verify(userRepository, times(1)).save(user);
    }


    @Test
    void shouldReturnUserById() {

        User user = new User();
        user.setId(1L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        Optional<User> result = userService.getUserById(1L);

        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());

    }


    @Test
    void shouldReturnAllUsers() {
        List<User> users = List.of(new User(), new User());

        when(userRepository.findAll()).thenReturn(users);

        ResponseEntity<List<User>> response = userService.getAllUsers();

        assertEquals(200, response.getStatusCode().value());
        assertEquals(2, response.getBody().size());
    }

    @Test
    void ShouldDeleteUser() {

        Long id = 1L;

        userService.removeUser(id);

        verify(userRepository, times(1)).deleteById(id);

    }


}
