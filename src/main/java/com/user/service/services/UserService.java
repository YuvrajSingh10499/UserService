package com.user.service.services;

import com.user.service.entities.User;

import java.util.List;

public interface UserService {

    // to create user
    User saveUser(User user);

    // to show all users
    List<User> getAllUsers();

    // to show single user
    User getUser(String id);

    // to update user
    User updateUser(User user);

    // to delete user
    Boolean deleteUser(String id);

}
