package com.example.demo.entity.user;

import com.example.demo.Jwt.MyUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class UserAuth {


    public static Long getUserAuthenticated() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        MyUserDetails user = (MyUserDetails) authentication.getPrincipal();

        return user.getId();

    }
}
