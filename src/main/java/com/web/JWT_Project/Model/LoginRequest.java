package com.web.JWT_Project.Model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
public class LoginRequest {
    private String username;
    private String password;
}
