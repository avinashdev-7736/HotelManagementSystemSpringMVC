package com.hotelmanagement.service.interfaces;

import com.hotelmanagement.model.entity.User;

import java.util.List;

public interface UserService {

    User createUser(User user);

    User getUserById(Long userId);

    User getUserByUsername(
            String username);

    List<User> getAllUsers();

    void updateUser(User user);

    void deleteUser(Long userId);

}