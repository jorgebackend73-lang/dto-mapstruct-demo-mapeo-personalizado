package com.example.controller;

// import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.UserResponse;
import com.example.entity.User;
import com.example.exception.ResourceNotFoundException;
import com.example.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Metodo que devuelve un usuario por el id
    @GetMapping(path = "/{id}")
    public UserResponse getUserById(@PathVariable long id) {

        return userService.getUserById(id);
    }

    @PostMapping("/users")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User _user = userService.save(
                User.builder()
                        .username(user.getUsername())
                        .password(user.getPassword())
                        .dateOfBirth(user.getDateOfBirth())
                        .status(user.getStatus())
                        .build());

        return new ResponseEntity<>(_user, HttpStatus.CREATED);
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<User> updateUser(@PathVariable("id") long id,
            @RequestBody User user) {
        User _user = userService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Not found User with id = "
                        + id));

        _user.setUsername(user.getUsername());
        _user.setPassword(user.getPassword());
        _user.setDateOfBirth(user.getDateOfBirth());
        _user.setStatus(user.getStatus());

        return new ResponseEntity<>(userService.save(_user), HttpStatus.OK);
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<HttpStatus> deleteUser(@PathVariable("id") long id) {
        userService.deleteById(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/users")
    public ResponseEntity<HttpStatus> deleteAllUsers() {
        userService.deleteAll();

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
