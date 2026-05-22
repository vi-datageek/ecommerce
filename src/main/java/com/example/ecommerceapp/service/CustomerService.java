package com.example.ecommerceapp.service;

import com.example.ecommerceapp.entity.Address;
import com.example.ecommerceapp.entity.Customer;
import com.example.ecommerceapp.exception.DuplicateResourceException;
import com.example.ecommerceapp.exception.ResourceNotFoundException;
import com.example.ecommerceapp.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {

        this.customerRepository = customerRepository;

    }

    public Customer createCustomer(Customer customer) {

        if (customerRepository.findByEmail(customer.getEmail()).isPresent()) {

            throw new DuplicateResourceException("Email already exists");
        }

        if (customerRepository.findByMobile(customer.getMobile()).isPresent()) {

            throw new DuplicateResourceException("Mobile number already exists");
        }

        return customerRepository.save(customer);

    }

    public List<Customer> getAllCustomers() {

        return customerRepository.findAll();

    }

    public Customer getCustomerById(Long id) {

        return customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

    }

    public Customer updateCustomer(Long id, Customer updatedCustomer) {

        Customer existingCustomer = getCustomerById(id);

        existingCustomer.setName(updatedCustomer.getName());
        if (!existingCustomer.getEmail()
                .equals(updatedCustomer.getEmail())) {

            if (customerRepository
                    .findByEmail(updatedCustomer.getEmail())
                    .isPresent()) {

                throw new DuplicateResourceException("Email already exists");
            }

            existingCustomer.setEmail(updatedCustomer.getEmail());
        }
        if (!existingCustomer.getEmail()
                .equals(updatedCustomer.getEmail())) {
            if (customerRepository
                .findByMobile(updatedCustomer.getMobile())
                .isPresent()) {

            throw new DuplicateResourceException("Mobile number already exists");

            }

            existingCustomer.setMobile(updatedCustomer.getMobile());

        }
        existingCustomer.setGender(updatedCustomer.getGender());

        return customerRepository.save(existingCustomer);

    }

    public Customer updateCustomerAddress(
            Long customerId,
            Address updatedAddress) {

        Customer customer = getCustomerById(customerId);

        Address existingAddress = customer.getAddress();

        if (updatedAddress.getStreet() != null) {

            existingAddress.setStreet(updatedAddress.getStreet());

        }

        if (updatedAddress.getCity() != null) {

            existingAddress.setCity(updatedAddress.getCity());

        }

        if (updatedAddress.getDistrict() != null) {

            existingAddress.setDistrict(updatedAddress.getDistrict());

        }

        if (updatedAddress.getState() != null) {

            existingAddress.setState(updatedAddress.getState());

        }

        if (updatedAddress.getPincode() != null) {

            existingAddress.setPincode(updatedAddress.getPincode());

        }

        customer.setAddress(existingAddress);

        return customerRepository.save(customer);

    }

    public void deleteCustomer(Long id) {

        Customer customer = getCustomerById(id);

        customerRepository.delete(customer);

    }



}