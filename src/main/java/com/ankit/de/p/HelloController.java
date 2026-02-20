package com.ankit.de.p;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    String sayHello () {
        return "Hello World";
    }

    @GetMapping("/login")
    String sayLogin () {
        return "Hello World";
    }

    @GetMapping("/public/{name}")
    String publicHello (@PathVariable String name) {
        return "Hello World "+ name;
    }
}
