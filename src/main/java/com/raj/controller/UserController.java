package com.raj.controller;

import com.raj.exception.UserException;
import com.raj.model.User;
import com.raj.repository.userrepository;
import com.raj.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class UserController
{
    @Autowired
   private UserService userService;

    @PostMapping("/api/user")
    public ResponseEntity<User> createUser(@RequestBody @Valid User user)
    {
        User created=userService.createUser(user);
        return new ResponseEntity<>(created, HttpStatus.CREATED);


    }

    @GetMapping("/api/users")
   public ResponseEntity<List<User>> getUsers()
   {
       List<User> list=userService.getUsers();
       return new ResponseEntity<>(list,HttpStatus.OK);
   }

    @GetMapping("/api/user/{id}")
    public ResponseEntity<User> userById(@PathVariable Long id) throws UserException {
        User user=userService.userById(id);
        return new ResponseEntity<>(user,HttpStatus.OK);

    }


    @PutMapping("/api/users/{id}")
    public ResponseEntity<User> updateUser(@RequestBody User user,@PathVariable Long id) throws Exception
    {
        User Updated=userService.updateUser(id, user);
        return new ResponseEntity<>(Updated,HttpStatus.OK);
    }
    @DeleteMapping("/api/user/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) throws Exception
    {
        User user=userService.deleteUser(id);
        return new ResponseEntity<>("Deleted",HttpStatus.ACCEPTED);
    }

}
