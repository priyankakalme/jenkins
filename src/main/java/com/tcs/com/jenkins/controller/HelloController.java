package com.tcs.com.jenkins.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/home")
public class HelloController {

    @GetMapping("/page")
    public String holme(){
        return "Hi from Jenkins change change 2nd for test the 2 nd job ";
    }
}
