package com.example.demo.controller;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MyController {


    @GetMapping("/{id}")
    String sayHello(@PathVariable("id") Long id) {
        if (id % 2 == 0)
            return "Hello Your Number is Even";
        else
            return "Hello Your Number is Odd";
    }


    @GetMapping("/hello")
    String sayHelloDifferently(@RequestParam Long id) {
        if (id % 2 == 0)
            return "Hello Your Number is Even";
        else
            return "Hello Your Number is Odd";
    }


}
