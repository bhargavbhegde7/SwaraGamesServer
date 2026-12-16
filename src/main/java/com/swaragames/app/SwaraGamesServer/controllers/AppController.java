package com.swaragames.app.SwaraGamesServer.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppController {
    @GetMapping("/")
    public String getRoot() {
        return "forward:/index.html";
    }
}
