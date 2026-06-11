package com.hotelmanagement.service.interfaces;

import com.hotelmanagement.model.entity.Customer;

import java.util.List;

public interface CustomerService {

    Customer createCustomer(
            Customer customer);

    Customer getCustomerById(
            Long customerId);

    Customer getCustomerByEmail(
            String email);

    Customer getCustomerByUserId(Long userId);

    List<Customer> getAllCustomers();

    void updateCustomer(
            Customer customer);

    void deleteCustomer(
            Long customerId);

}