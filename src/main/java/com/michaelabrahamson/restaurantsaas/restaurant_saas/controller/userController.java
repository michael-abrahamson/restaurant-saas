package com.michaelabrahamson.restaurantsaas.restaurant_saas.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/users")
public class userController {
    
    @GetMapping
    public String sanityCheck() {
        return "OK";
    }
    
}
