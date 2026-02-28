package com.security1.Security1;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/hello")
    public String greet(){
        return "Hello-World";
    }

    @GetMapping("/hi")
    public String hi(){
        return "HI_PEOPLE";
    }
}
