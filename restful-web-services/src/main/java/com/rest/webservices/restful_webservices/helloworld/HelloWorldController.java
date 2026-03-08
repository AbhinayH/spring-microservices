package com.rest.webservices.restful_webservices.helloworld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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

    //path parameter
    //hello-world/path-variable/{name}
    @GetMapping(path="hello-world/path-variable/{name}")
    public HellowWorldBean helloWorldPathVariable(@PathVariable String name){
        return new HellowWorldBean(String.format("hello message, %s", name));
    }
}
