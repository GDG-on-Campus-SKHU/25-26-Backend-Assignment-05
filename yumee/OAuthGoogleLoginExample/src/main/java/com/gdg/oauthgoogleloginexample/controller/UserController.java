package com.gdg.oauthgoogleloginexample.controller;

import com.gdg.oauthgoogleloginexample.domain.User;
import com.gdg.oauthgoogleloginexample.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final AuthService authService;

    @GetMapping("/getUser")
    public User getUser(Principal principal) {
        return authService.getUser(principal);
    }
}
