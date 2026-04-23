package com.example.demo.serviceTest;

import com.example.demo.Jwt.MyUserDetails;
import com.example.demo.entity.user.Role;
import com.example.demo.entity.user.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.MyUserDetailsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MyUserDetailsServiceTest {


    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private MyUserDetailsService myUserDetailsService;


    @Test
    void shouldLoadUserByUsername() {

      User user = new User();
      user.setId(1L);
      user.setName("test");
      user.setEmail("mail");
      user.setPassword("123");
      user.setRole(Role.USER);

      when(userRepository.findByName("test")).thenReturn(Optional.of(user));

      MyUserDetails result = myUserDetailsService.loadUserByUsername("test");

      assertEquals(result.getUsername(),"test");
      assertEquals(result.getPassword(),"123");

    }

    @Test
    void shouldThrowIfUserNotFound() {
      when(userRepository.findByName("test")).thenReturn(Optional.empty());

      assertThrows(UsernameNotFoundException.class,() -> myUserDetailsService.loadUserByUsername("test"));
    }


}
