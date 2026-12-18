package com.example.testGym.controller;

import com.example.testGym.model.CurrentUser;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    @GetMapping("/me")
    public CurrentUser me(Authentication authentication) {
        CurrentUser currentUser = new CurrentUser();
        currentUser.setUsername(authentication.getName());
        currentUser.setRole(authentication.getAuthorities().iterator().next().getAuthority());
        return currentUser;
    }
}
