package com.hotelmanagement.service.impl;

import com.hotelmanagement.exception.BusinessException;
import com.hotelmanagement.exception.UserNotFoundException;
import com.hotelmanagement.model.entity.User;
import com.hotelmanagement.repository.impl.UserRepositoryImpl;
import com.hotelmanagement.repository.interfaces.UserRepository;
import com.hotelmanagement.service.interfaces.UserService;
import com.hotelmanagement.util.PasswordUtil;
import com.hotelmanagement.util.ValidationUtil;

import java.util.List;

public class UserServiceImpl
        implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl() {

        this.userRepository =
                new UserRepositoryImpl();
    }

    @Override
    public User createUser(User user) {

        validateUser(user);

        user.setPassword(
                PasswordUtil.encryptPassword(
                        user.getPassword()
                )
        );

        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long userId) {

        return userRepository.findById(userId)
                .orElseThrow(
                        () -> new UserNotFoundException(
                                "User not found with id : "
                                        + userId
                        )
                );
    }

    @Override
    public User getUserByUsername(
            String username) {

        return userRepository.findByUsername(
                        username
                )
                .orElseThrow(
                        () -> new UserNotFoundException(
                                "User not found with username : "
                                        + username
                        )
                );
    }

    @Override
    public List<User> getAllUsers() {

        return userRepository.findAll();
    }

    @Override
    public void updateUser(User user) {

        validateUser(user);

        userRepository.update(user);
    }

    @Override
    public void deleteUser(Long userId) {

        User user =
                getUserById(userId);

        userRepository.delete(
                user.getUserId()
        );
    }

    private void validateUser(
            User user) {

        if(user == null) {

            throw new BusinessException(
                    "User cannot be null"
            );
        }

        if(user.getUsername() == null
                || user.getUsername().isBlank()) {

            throw new BusinessException(
                    "Username cannot be empty"
            );
        }

        if(!ValidationUtil.isValidPassword(
                user.getPassword()
        )) {

            throw new BusinessException(
                    "Password must contain at least 6 characters"
            );
        }

        if(user.getRole() == null) {

            throw new BusinessException(
                    "Role is required"
            );
        }
    }
}