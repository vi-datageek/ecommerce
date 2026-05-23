package com.example.ecommerceapp.controller;

import com.example.ecommerceapp.entity.Address;
import com.example.ecommerceapp.entity.Customer;
import com.example.ecommerceapp.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(
            CustomerService customerService) {

        this.customerService = customerService;
    }

    @PostMapping("/create")
    public Customer createFreshCustomer(
            @RequestBody Customer customer) {
        System.out.println(customer);

        return customerService.createCustomer(customer);
    }

    @GetMapping("/get/all")
    public List<Customer> getAllCustomers() {

        return customerService.getAllCustomers();
    }

    @GetMapping("/get/{id}")
    public Customer getCustomerById(
            @PathVariable Long id) {

        return customerService.getCustomerById(id);
    }

    @PutMapping("/update/{id}")
    public Customer updateCustomer(
            @PathVariable Long id,
            @RequestBody Customer customer) {

        return customerService.updateCustomer(id, customer);
    }

    @PatchMapping("/update/{id}/address")
    public Customer updateCustomerAddress(
            @PathVariable Long id,
            @RequestBody Address address) {

        return customerService
                .updateCustomerAddress(id, address);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteCustomer(
            @PathVariable Long id) {

        customerService.deleteCustomer(id);

        return "Customer deleted successfully";
    }

}