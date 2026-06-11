package com.hotelmanagement.service.interfaces;

import com.hotelmanagement.model.entity.Customer;
import com.hotelmanagement.model.entity.User;

public interface AuthService {

    User login(
            String username,
            String password);

    Customer register(
            User user,
            Customer customer);

}