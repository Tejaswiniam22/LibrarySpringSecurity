package com.example.librarysecurity.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/", "/home"})
    public String home(Authentication authentication, Model model) {
        model.addAttribute("username", authentication != null ? authentication.getName() : "Guest");
        return "home";
    }

    @GetMapping("/about")
    public String about(Authentication authentication, Model model) {
        model.addAttribute("username", authentication != null ? authentication.getName() : "Guest");
        return "about";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/access-denied")
    public String accessDenied(Authentication authentication, Model model) {
        model.addAttribute("username", authentication != null ? authentication.getName() : "Guest");
        return "access-denied";
    }
}
