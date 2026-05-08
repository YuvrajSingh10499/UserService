package com.user.service.services.impl;

import com.user.service.entities.User;
import com.user.service.exception.CustomException;
import com.user.service.repository.UserRepository;
import com.user.service.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Override
    public User saveUser(User user) {
        int number = new Random().nextInt(9000) + 1000;
        user.setUserId(user.getName().split(" ")[0] + String.valueOf(number));
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String id) {
        return userRepository.findById(id).orElseThrow(() -> new CustomException("given id is not found !! : "+id));
    }

    @Override
    public User updateUser(User user) {
        return null;
    }

    @Override
    public Boolean deleteUser(String id) {
        return null;
    }
}
