package org.example;

import java.math.BigDecimal;

public final class CustomerAccount {
    private final Customer holder;

    CustomerAccount(Customer holder) {
        this.holder = holder;
    }

    public Customer getHolder() {
        return holder;
    }

    public BigDecimal accountBalance() {
        // Part 1 only opens accounts. No transactions have been posted.
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        return holder + ", balance: " + accountBalance();
    }
}
