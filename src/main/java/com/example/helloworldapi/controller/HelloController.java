package com.example.helloworldapi.controller;

import com.example.helloworldapi.model.HelloResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public HelloResponse hello(@RequestParam(name = "name", defaultValue = "World") String name) {
        String trimmedName = name.trim();
        return new HelloResponse("Hello " + trimmedName + "!");
    }
}
