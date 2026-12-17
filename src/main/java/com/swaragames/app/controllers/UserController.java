package com.swaragames.app.controllers;

import java.util.Map;

import com.swaragames.app.entity.User;
import com.swaragames.app.svc.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/user")
    public Map<String, Object> getUser(
            @AuthenticationPrincipal OAuth2User principal) {

        User user = new com.swaragames.app.entity.User();
        user.setEmail(principal.getAttribute("email"));
        user.setName(principal.getAttribute("name"));
        user.setPicture(principal.getAttribute("picture"));
        userService.getUserRepository().save(user);

        return Map.of(
                "name", principal.getAttribute("name"),
                "email", principal.getAttribute("email"),
                "picture", principal.getAttribute("picture")
        );
    }
}