package com.raj.service.impl;

import com.raj.exception.UserException;
import com.raj.model.User;
import com.raj.repository.userrepository;
import com.raj.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService
{
    private final userrepository userrepo;

    @Override
    public User createUser(User user) {
        return userrepo.save(user);
    }

    @Override
    public User userById(Long id) throws UserException {
        Optional<User> optional=userrepo.findById(id);

        if(optional.isPresent())
        {
            return optional.get();
        }
        throw new UserException("user not found");
    }

    @Override
    public List<User> getUsers() {
        List<User> users= userrepo.findAll();
        return users;
    }

    @Override
    public User updateUser(Long id, User user) throws UserException {
        Optional<User> optional=userrepo.findById(id);
        if (optional.isEmpty())
        {
            throw new UserException("user not found with id"+id);
        }
        User exist=optional.get();
        exist.setFullname(user.getFullname());
        exist.setEmail(user.getEmail());
        exist.setPhone(user.getPhone());
        exist.setRole(user.getRole());
        exist.setUsername(user.getUsername());

        return userrepo.save(exist);
    }

    @Override
    public User deleteUser(Long id) throws UserException {
        Optional<User> optional=userrepo.findById(id);

        if(optional.isEmpty())
        {
            throw new UserException("user not found");
        }
        userrepo.deleteById(optional.get().getId());


        return null;
    }
}
