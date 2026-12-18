package org.example;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public final class CustomerAccount {
    private final UUID customerId = UUID.randomUUID();
    private final String name;
    private final BigDecimal balance;

    CustomerAccount(String name) {
        this.name = Objects.requireNonNull(name, "name");
        this.balance = BigDecimal.ZERO;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return name + " (" + customerId + "), balance: " + balance;
    }
}
