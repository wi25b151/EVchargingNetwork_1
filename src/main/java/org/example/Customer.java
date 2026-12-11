package org.example;

import java.util.Objects;
import java.util.UUID;

public final class Customer {
    private final UUID customerId = UUID.randomUUID();
    private final String name;
    private final CustomerAccount account;

    Customer(String name) {
        this.name = Objects.requireNonNull(name, "name");
        this.account = new CustomerAccount(this);
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public CustomerAccount getAccount() {
        return account;
    }

    @Override
    public String toString() {
        return name + " (" + customerId + ")";
    }
}
