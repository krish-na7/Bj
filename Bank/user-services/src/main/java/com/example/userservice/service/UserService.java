package com.example.userservice.service;

import com.example.userservice.entity.User;
import com.example.userservice.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder encoder;

    public boolean usernameExists(
            String username){

        return repository
                .findByUsername(username)
                .isPresent();

    }

    public void register(User user){

        user.setPassword(
                encoder.encode(
                        user.getPassword()
                )
        );

        repository.save(user);

    }

    public User login(
            String username,
            String password){

        Optional<User> optional =
                repository.findByUsername(
                        username
                );

        if(optional.isPresent()){

            User user = optional.get();

            if(encoder.matches(
                    password,
                    user.getPassword())){

                return user;

            }

        }

        return null;

    }

}