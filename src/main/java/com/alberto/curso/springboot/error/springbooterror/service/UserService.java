package com.alberto.curso.springboot.error.springbooterror.service;

import com.alberto.curso.springboot.error.springbooterror.models.User;

import java.util.List;
import java.util.Optional;


public interface UserService {


    List<User> findAll();
    Optional<User> findById(Long id);
}
