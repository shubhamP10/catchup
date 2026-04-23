package com.example.catchup.controller;

import com.example.catchup.domain.User;
import com.example.catchup.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1")
public class CatchupController {

    @Autowired
    private UserService userService;

    @GetMapping(value = "/getUsers",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<User>> getUsers() {
       List<User> users = userService.getAllUsers();

       return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @PostMapping(value = "/addUser", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<User> addUser(@RequestBody User user) {
        User user1 = userService.insertUser(user);
        return  new ResponseEntity<>(user1, HttpStatus.CREATED);
    }

    @PatchMapping(value = "/updateUser/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<User> updateUser(@PathVariable Long id,@RequestBody User user) {
        User user1 = userService.updateUser(id,user);
        return  new ResponseEntity<>(user1, HttpStatus.OK);
    }

    @PostMapping(value = "/deleteUser/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return  new ResponseEntity<>(" User Deleted: "+id,HttpStatus.OK);
    }
}
