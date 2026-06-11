package com.hotelmanagement.repository.interfaces;

import com.hotelmanagement.model.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository {

    Customer save(Customer customer);

    Optional<Customer> findById(Long customerId);

    Customer findByUserId(Long userId);

    Optional<Customer> findByEmail(String email);

    List<Customer> findAll();

    void update(Customer customer);

    void delete(Long customerId);

}