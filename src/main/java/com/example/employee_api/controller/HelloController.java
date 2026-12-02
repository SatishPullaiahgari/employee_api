
package com.example.employee_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public String hello() {
        return "My first Spring Boot API!";
    }
    
    @GetMapping("/api/welcome")
    public String sayWelocme() {
    	return "welcome to the first program";
    }
}
