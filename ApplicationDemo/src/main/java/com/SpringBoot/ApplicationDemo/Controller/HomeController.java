package com.SpringBoot.ApplicationDemo.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    public String greet(){
        return "Welcome to Java Universe....!";
    }

    @RequestMapping("/login")
    @ResponseBody
    public String Login(){
        return "Welcome to LoginPage....!";
    }
}
