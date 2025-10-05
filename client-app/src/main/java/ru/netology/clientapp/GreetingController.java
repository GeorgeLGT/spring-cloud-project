package ru.netology.clientapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    @Autowired
    private Environment environment;

    @GetMapping("/")
    public String get() {
        String profile = environment.getProperty("spring.profiles.active");
        return "Active profile: " + (profile != null ? profile : "default");
    }
}