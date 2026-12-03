package com.web.JWT_Project.security.FilterChain;

import com.web.JWT_Project.Model.LoginRequest;
import com.web.JWT_Project.security.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.filter.OncePerRequestFilter;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

public class JwtAuthenticationFilter1 extends OncePerRequestFilter {
    @Value("${jwt.expiration}")
    long keyExpiryTime;

    AuthenticationManager authenticationManager;
    JwtUtil jwtUtil;

    public JwtAuthenticationFilter1(AuthenticationManager authenticationManager,JwtUtil jwtUtil){
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        if(!request.getServletPath().equals("/login")){
            filterChain.doFilter(request,response);
            return;
        }

        ObjectMapper objectMapper = new ObjectMapper();
        LoginRequest login = objectMapper.readValue(request.getInputStream(),LoginRequest.class);

        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(login.getUsername(),login.getPassword());
        Authentication usernamePasswordAuthenticationResult = authenticationManager.authenticate(usernamePasswordAuthenticationToken);

        if(usernamePasswordAuthenticationResult.isAuthenticated()){
            // generate jwt token

            String token =  jwtUtil.generateToken(login.getUsername(),keyExpiryTime);
            response.setHeader("Authorization","Bearer "+token);
        }
    }
}
