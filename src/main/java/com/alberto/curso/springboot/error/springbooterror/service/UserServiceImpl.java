package com.alberto.curso.springboot.error.springbooterror.service;

import com.alberto.curso.springboot.error.springbooterror.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private List<User> users;


    @Override
    public List<User> findAll() {
        return users;
    }

    @Override
    public Optional<User> findById(Long id) {
        User user = null;

        for (User u : users){
            if(u.getId() == id){
                user = u;
                break;
            }
        }
        return Optional.ofNullable(user);
    }
}
