package com.hotelmanagement.service.impl;

import com.hotelmanagement.exception.BusinessException;
import com.hotelmanagement.exception.CustomerNotFoundException;
import com.hotelmanagement.model.entity.Customer;
import com.hotelmanagement.repository.impl.CustomerRepositoryImpl;
import com.hotelmanagement.repository.interfaces.CustomerRepository;
import com.hotelmanagement.service.interfaces.CustomerService;
import com.hotelmanagement.util.ValidationUtil;

import java.util.List;

public class CustomerServiceImpl
        implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl() {

        this.customerRepository =
                new CustomerRepositoryImpl();
    }

    @Override
    public Customer createCustomer(
            Customer customer) {

        validateCustomer(customer);

        return customerRepository.save(
                customer
        );
    }

    @Override
    public Customer getCustomerById(
            Long customerId) {

        return customerRepository.findById(
                        customerId
                )
                .orElseThrow(
                        () -> new CustomerNotFoundException(
                                "Customer not found with id : "
                                        + customerId
                        )
                );
    }

    @Override
    public Customer getCustomerByUserId(Long userId) {

        return customerRepository.findByUserId(userId);
    }

    @Override
    public Customer getCustomerByEmail(
            String email) {

        return customerRepository.findByEmail(
                        email
                )
                .orElseThrow(
                        () -> new CustomerNotFoundException(
                                "Customer not found with email : "
                                        + email
                        )
                );
    }

    @Override
    public List<Customer> getAllCustomers() {

        return customerRepository.findAll();
    }

    @Override
    public void updateCustomer(
            Customer customer) {

        validateCustomer(customer);

        customerRepository.update(
                customer
        );
    }

    @Override
    public void deleteCustomer(
            Long customerId) {

        getCustomerById(customerId);

        customerRepository.delete(
                customerId
        );
    }

    private void validateCustomer(
            Customer customer) {

        if(customer == null) {

            throw new BusinessException(
                    "Customer cannot be null"
            );
        }

        if(customer.getFirstName() == null
                || customer.getFirstName().isBlank()) {

            throw new BusinessException(
                    "First name is required"
            );
        }

        if(customer.getLastName() == null
                || customer.getLastName().isBlank()) {

            throw new BusinessException(
                    "Last name is required"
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

        if(customer.getUser() == null) {

            throw new BusinessException(
                    "Customer must be associated with a user"
            );
        }
    }
}