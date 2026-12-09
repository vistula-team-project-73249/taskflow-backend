package com.taskflow.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> home() {

        return Map.of(
                "application", "TaskFlow",
                "message", "TaskFlow Backend is running!",
                "status", "UP"
        );
    }
}