package com.portfolio.nestdecolauncher;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/{version}/hello", version = "v1")
public class HelloController {
    @GetMapping
    public String getHello() {
        return "Hello, world! from Nestdeco monolith";
    }
}
