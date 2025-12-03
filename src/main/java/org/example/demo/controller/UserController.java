package org.example.demo.controller;

import org.example.demo.service.DummyUserService;
import org.example.demo.service.DummyUserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final DummyUserService userService;

    public UserController(DummyUserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public String getUser(@PathVariable int id) {
        return userService.getUserById(id);
    }
}
