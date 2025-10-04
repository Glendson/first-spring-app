package com.tomazetto.first_spring_app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tomazetto.first_spring_app.service.HelloWorldService;

@RestController
@RequestMapping("/hello")
public class HelloWorldController {

    @Autowired
    private HelloWorldService helloWorldService;
    
    @GetMapping
    public String helloWorld() {
        return helloWorldService.getHelloMessage("Glendson");
    }
}
