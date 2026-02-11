package com.michaelabrahamson.restaurantsaas.restaurant_saas.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health")
public class healthController {
    @RequestMapping
    public String healthCheck() {
        return "Service is running";
    }
}
