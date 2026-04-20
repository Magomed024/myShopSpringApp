package com.example.demo.service;

import com.example.demo.Jwt.MyUserDetails;
import com.example.demo.entity.user.User;
import com.example.demo.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class MyUserDetailsService implements UserDetailsService {


    private final UserRepository userRepository;

    public MyUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public MyUserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepository.findByName(username)
                .orElseThrow(() -> new UsernameNotFoundException("user not found"));

        return new MyUserDetails(
                user.getRole(),
                user.getName(),
                user.getPassword(),
                user.getEmail(),
                user.getId()
        );

    }


}
