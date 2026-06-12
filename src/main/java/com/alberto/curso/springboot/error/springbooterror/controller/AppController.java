package com.alberto.curso.springboot.error.springbooterror.controller;

import com.alberto.curso.springboot.error.springbooterror.exception.UserNotFoundException;
import com.alberto.curso.springboot.error.springbooterror.models.User;
import com.alberto.curso.springboot.error.springbooterror.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/app")
public class AppController {

    @Autowired
    private UserService service;

    @GetMapping
    public String index(){

//        int value = 100/0;

        int value = Integer.parseInt("19x");
        return "ok 200";
    }

    @GetMapping("/show/{id}")
    public User show(@PathVariable(name = "id") Long id){
     User user = service.findById(id).orElseThrow(()-> new UserNotFoundException("Error el usuario no existe"));

//        Optional<User> optionalUser = service.findById(id);

//        if(optionalUser.isEmpty()){
//            return ResponseEntity.notFound().build();
//        }
        System.out.println(user.getLastname());
//        return ResponseEntity.ok(optionalUser);
        return user;

    }
}
