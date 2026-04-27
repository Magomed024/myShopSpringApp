package com.example.demo.Jwt;


import com.example.demo.service.MyUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;


public class JwtAuthFilter extends OncePerRequestFilter {


    private final JwtUtil jwtUtil;
    private final MyUserDetailsService myUserDetailsService;

    public JwtAuthFilter(JwtUtil jwtUtil, MyUserDetailsService myUserDetailsService) {
        this.jwtUtil = jwtUtil;
        this.myUserDetailsService = myUserDetailsService;
    }


    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();

        return path.startsWith("/success")
                || path.startsWith("/cancel")
                || path.startsWith("/api/users/register")
                || path.startsWith("/api/users/login");
    }


    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {



        System.out.println("FILTER HIT: " + request.getServletPath());

        String header = request.getHeader("Authorization");

        try {
            if (header != null && header.startsWith("Bearer ")) {

                String token = header.substring(7);

                String name = jwtUtil.extractUsername(token);


                if (name != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                    MyUserDetails myUserDetails = myUserDetailsService.loadUserByUsername(name);

                    UsernamePasswordAuthenticationToken auth =
                            new UsernamePasswordAuthenticationToken(myUserDetails, null, myUserDetails.getAuthorities());

                    SecurityContextHolder.getContext().setAuthentication(auth);

                }

            }
        } catch (Exception ex) {

            logger.error("JWT error", ex);

        }

        filterChain.doFilter(request, response);

    }


}
