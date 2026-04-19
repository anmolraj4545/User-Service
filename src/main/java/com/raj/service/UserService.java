package com.raj.service;

import com.raj.exception.UserException;
import com.raj.model.User;

import java.util.List;

public interface UserService
{
    User createUser(User user);
    User userById(Long id) throws UserException;
    List<User> getUsers();
    User updateUser(Long id,User user) throws UserException;
    User deleteUser(Long id) throws UserException;
}
