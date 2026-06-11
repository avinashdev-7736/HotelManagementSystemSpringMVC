package com.hotelmanagement.repository.interfaces;

import com.hotelmanagement.model.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {

    User save(User user);

    Optional<User> findById(Long userId);

    Optional<User> findByUsername(String username);

    List<User> findAll();

    void update(User user);

    void delete(Long userId);

}