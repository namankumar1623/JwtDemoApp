package com.web.JWT_Project.Controller;

import com.web.JWT_Project.Model.UserAuthEntity;
import com.web.JWT_Project.Service.UserAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserAuthController {
    @Autowired
    private UserAuthService userAuthService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserAuthEntity user) {
        // set hashed password
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // save user
        userAuthService.save(user);
        return ResponseEntity.ok("User registered successfully");
    }
}
