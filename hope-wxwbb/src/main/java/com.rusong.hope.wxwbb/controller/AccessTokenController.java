package com.example.wechat.controller;

import com.example.wechat.service.AccessTokenService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wechat/token")
public class AccessTokenController {

    private final AccessTokenService tokenService;

    public AccessTokenController(AccessTokenService tokenService) {
        this.tokenService = tokenService;
    }

    @GetMapping
    public String getAccessToken() {
        return tokenService.getAccessToken();
    }
}
