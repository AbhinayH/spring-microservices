package com.rest.webservices.restful_webservices.user;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
public class UserResource {

    private UserDaoService userService;

    public UserResource(UserDaoService userService) {
        this.userService = userService;
    }

    @GetMapping(path = "/users")
    public List<User> getAllUsers(){
        return userService.findAll();
    }

    @GetMapping(path = "/users/{id}")
    public List<User> getUser(@PathVariable Integer id){
        return userService.getUser(id);
    }

    @PostMapping(path = "/users")
    public ResponseEntity<User> createAndSaveUser(@RequestBody User user){
      // userService.createAndSaveUser(user);
      // return ResponseEntity.created(null).build();

        //below code is to send a location of newly created user as part of response
        User savedUser = userService.createAndSaveUser(user);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savedUser.getId()).toUri();
        return ResponseEntity.created(location).build();
    }

}
