package com.cognizant.customer_service.service;

import com.cognizant.customer_service.model.Customer;

import java.util.ArrayList;
import java.util.List;

public class CustomerService {

    private final List<Customer> customers = new ArrayList<>();

    public CustomerService() {

        customers.add(new Customer(101, "Deepika", "Hyderabad"));
        customers.add(new Customer(102, "Rahul", "Bangalore"));
        customers.add(new Customer(103, "Priya", "Chennai"));
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public Customer getCustomer(int id) {

        return customers.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}