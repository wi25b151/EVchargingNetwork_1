package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class CustomerManager {
    private final List<Customer> customers = new ArrayList<>();

    public Customer register(String name) {
        Customer customer = new Customer(name);
        customers.add(customer);
        return customer;
    }

    public List<Customer> listCustomers() {
        return List.copyOf(customers);
    }

    public Optional<Customer> findById(UUID id) {
        return customers.stream().filter(customer -> customer.getCustomerId().equals(id)).findFirst();
    }

    @Override
    public String toString() {
        return customers.stream().map(customer -> customer.getAccount().toString())
                .collect(Collectors.joining("\n"));
    }
}
