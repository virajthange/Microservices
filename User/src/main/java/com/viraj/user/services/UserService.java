package com.viraj.user.services;

import com.viraj.user.entities.User;

import java.util.List;

public interface UserService {
    User createUser(User user);

    User getUser(String id);

    List<User> getAllUsers();

}
