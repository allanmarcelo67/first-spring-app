package com.allan.first_spring_app.controller;

import com.allan.first_spring_app.service.HelloWorldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello-world")
public class HelloworldController {



    @Autowired
    private  HelloWorldService helloWorldService;



    // post, get, delete, put, patch , options , head : metodos http
    @GetMapping
    public String helloWorld(){

        return helloWorldService.helloWorld(" Allan ");
    }

    @PostMapping("/{id}")
    public String helloWorldPost(@PathVariable @PatchVariable("id") String id,@RequestBody User body){
        return "Hello World " + body.getName() + id;
    }
}
