package com.rest.webservices.restful_web_services.helloworld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {

    @GetMapping(path = "/hello-world")
    public  String helloWorld(){
        return "hello Abhinay";
    }

    @GetMapping(path="hello-world-bean")
    public HellowWorldBean helloWorldBean(){
        return new HellowWorldBean("hello message");
    }
}
