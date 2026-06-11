package com.hotelmanagement.service.impl;

import com.hotelmanagement.exception.BusinessException;
import com.hotelmanagement.exception.InvalidCredentialsException;
import com.hotelmanagement.model.entity.Customer;
import com.hotelmanagement.model.entity.User;
import com.hotelmanagement.repository.impl.CustomerRepositoryImpl;
import com.hotelmanagement.repository.impl.UserRepositoryImpl;
import com.hotelmanagement.repository.interfaces.CustomerRepository;
import com.hotelmanagement.repository.interfaces.UserRepository;
import com.hotelmanagement.service.interfaces.AuthService;
import com.hotelmanagement.util.PasswordUtil;
import com.hotelmanagement.util.ValidationUtil;

import java.util.Optional;

public class AuthServiceImpl
        implements AuthService {

    private final UserRepository userRepository;

    private final CustomerRepository customerRepository;

    public AuthServiceImpl() {

        this.userRepository =
                new UserRepositoryImpl();

        this.customerRepository =
                new CustomerRepositoryImpl();
    }

    @Override
    public User login(
            String username,
            String password) {

        Optional<User> optionalUser =
                userRepository.findByUsername(
                        username
                );

        if(optionalUser.isEmpty()) {

            throw new InvalidCredentialsException(
                    "Invalid username or password"
            );
        }

        User user =
                optionalUser.get();

        if(!PasswordUtil.matches(
                password,
                user.getPassword()
        )) {

            throw new InvalidCredentialsException(
                    "Invalid username or password"
            );
        }

        return user;
    }

    @Override
    public Customer register(
            User user,
            Customer customer) {

        validateUser(user);

        validateCustomer(customer);

        Optional<User> existingUser =
                userRepository.findByUsername(
                        user.getUsername()
                );

        if(existingUser.isPresent()) {

            throw new BusinessException(
                    "Username already exists"
            );
        }

        Optional<Customer> existingCustomer =
                customerRepository.findByEmail(
                        customer.getEmail()
                );

        if(existingCustomer.isPresent()) {

            throw new BusinessException(
                    "Email already exists"
            );
        }

        user.setPassword(
                PasswordUtil.encryptPassword(
                        user.getPassword()
                )
        );

        User savedUser =
                userRepository.save(user);

        customer.setUser(savedUser);

        return customerRepository.save(
                customer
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
                    "Username is required"
            );
        }

        if(!ValidationUtil.isValidPassword(
                user.getPassword()
        )) {

            throw new BusinessException(
                    "Invalid password"
            );
        }
    }

    private void validateCustomer(
            Customer customer) {

        if(customer == null) {

            throw new BusinessException(
                    "Customer cannot be null"
            );
        }

        if(!ValidationUtil.isValidEmail(
                customer.getEmail()
        )) {

            throw new BusinessException(
                    "Invalid email"
            );
        }

        if(!ValidationUtil.isValidPhone(
                customer.getPhone()
        )) {

            throw new BusinessException(
                    "Invalid phone number"
            );
        }
    }
}