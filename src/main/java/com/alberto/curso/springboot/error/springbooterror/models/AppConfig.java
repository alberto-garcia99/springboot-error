package com.alberto.curso.springboot.error.springbooterror.models;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class AppConfig {

    @Bean
    List<User> UserServiceImpl(){

      List<User> users = new ArrayList<>();
        users.add(new User(1, "Alberto", "Carrera"));
        users.add(new User(2, "Ana  ", "Castano"));
        users.add(new User(3, "Carlos", "Perez"));
        users.add(new User(4, "Fernando", "Mai"));

        return users;
    }
}



