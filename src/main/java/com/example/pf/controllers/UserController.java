package com.example.pf.controllers;

import com.example.pf.exceptions.ForbiddenException;
import com.example.pf.models.RegisterUserDTO;
import com.example.pf.models.UpdateUserDTO;
import com.example.pf.models.User;
import com.example.pf.models.UserPapel;
import com.example.pf.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping
    public List<User> listUsers() {
        return userService.listUsers();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.getUser(id);
    }

    @PostMapping
    public void registerUser(@RequestBody RegisterUserDTO request, @RequestHeader("X-USER-ID") Long userId) {
        if (userService.getUserPapel(userId).equals(UserPapel.ADMIN)) {
            userService.registerUser(request);
            return;
        }
        throw new ForbiddenException("User not authorized");
    }

    @PutMapping
    public void updateUser(@RequestBody UpdateUserDTO request, @RequestHeader("X-USER-ID") Long userId) {
        if (userService.getUserPapel(userId).equals(UserPapel.ADMIN)) {
            userService.updateUser(request);
            return;
        }
        throw new ForbiddenException("User not authorized");
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id, @RequestHeader("X-USER-ID") Long userId) {
        if (userService.getUserPapel(userId).equals(UserPapel.ADMIN)) {
            userService.deleteUser(id);
            return;
        }
        throw new ForbiddenException("User not authorized");
    }
}
