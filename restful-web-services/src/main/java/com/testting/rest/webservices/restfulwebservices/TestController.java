package com.testting.rest.webservices.restfulwebservices;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @GetMapping(path= "/hello-world")
    public String helloWorldBean(){
        System.out.println("test");
        return "Hello World";
    }

}
