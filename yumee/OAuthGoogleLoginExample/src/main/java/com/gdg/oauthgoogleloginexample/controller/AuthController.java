package com.gdg.oauthgoogleloginexample.controller;

import com.gdg.oauthgoogleloginexample.dto.TokenDto;
import com.gdg.oauthgoogleloginexample.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/oauth2")
@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @GetMapping("/callback/google")
    public TokenDto googleCallback(@RequestParam("code") String code) {

        String googleAccessToken = authService.getGoogleAccessToken(code);

        return authService.loginOrSignUp(googleAccessToken);
    }
}

