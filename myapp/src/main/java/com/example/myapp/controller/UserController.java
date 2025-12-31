package com.example.myapp.controller;

import com.example.myapp.model.Anu;
import com.example.myapp.Repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/anu")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping
    public Anu createUser(@RequestBody  Anu user) {
        return userRepository.save(user);
    }

    @GetMapping
    public List<Anu> getAllUsers() {
        return userRepository.findAll();
    }
}
