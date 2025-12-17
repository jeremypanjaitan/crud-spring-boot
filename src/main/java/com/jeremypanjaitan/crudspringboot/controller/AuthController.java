package com.jeremypanjaitan.crudspringboot.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller for authentication-related pages
 * Handles login and logout page requests
 */
@Controller
public class AuthController {

    /**
     * Redirect root to books page
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/books";
    }

    /**
     * Display the login page
     * If user is already authenticated, redirect to books page
     */
    @GetMapping("/login")
    public String login() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        // Check if user is authenticated and not anonymous
        if (authentication != null && authentication.isAuthenticated()
                && !authentication.getPrincipal().equals("anonymousUser")) {
            return "redirect:/books";
        }

        return "login";
    }
}
