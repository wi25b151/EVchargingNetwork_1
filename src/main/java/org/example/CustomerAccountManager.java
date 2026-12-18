package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class CustomerAccountManager {
    private final List<CustomerAccount> accounts = new ArrayList<>();

    public CustomerAccount createCustomerAccount(String name) {
        CustomerAccount account = new CustomerAccount(name);
        accounts.add(account);
        return account;
    }

    public List<CustomerAccount> viewCustomerAccounts() {
        return List.copyOf(accounts);
    }

    public Optional<CustomerAccount> viewCustomerAccount(UUID customerId) {
        return accounts.stream().filter(account -> account.getCustomerId().equals(customerId)).findFirst();
    }

    @Override
    public String toString() {
        return accounts.stream().map(CustomerAccount::toString).collect(Collectors.joining("\n"));
    }
}
