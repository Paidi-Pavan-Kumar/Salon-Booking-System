package com.pavsol.controller;

import com.pavsol.exception.UserException;
import com.pavsol.modal.User;
import com.pavsol.repository.UserRepository;
import com.pavsol.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class UserController {


    private final UserService userService;

    @PostMapping("/api/users")
    public ResponseEntity<User> createUser(@RequestBody @Valid User user) {
        User createdUser = userService.createUser(user);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }


    @GetMapping("/api/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @GetMapping("/api/users/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable("userId") Long id) throws UserException {
        User user = userService.getUserById(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }


    @PutMapping("/api/users/{userId}")
    public ResponseEntity<User> updateUser(@RequestBody User user,
                           @PathVariable("userId") Long id) throws UserException {

        User updatedUser = userService.updateUser(id, user);
        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }

    @DeleteMapping("/api/users/{userId}")
    public ResponseEntity<String> deleteUserById(@PathVariable("userId") Long id) throws UserException {
        userService.deleteUser(id);
        return new ResponseEntity<>("User Deleted", HttpStatus.ACCEPTED);
    }

//    @GetMapping("/api/users")
//    public User getUser() {
//        User user = new User();
//        user.setEmail("pavan@gmail.com");
//        user.setFullName("Code with pavan");
//        user.setPhone("+91 9999988888");
//        user.setRole("Customer");
//        return user;
//    }
}
