package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

public class CustomerSteps {
    private final CustomerManager customers = new CustomerManager();
    private final Map<UUID, String> registeredNames = new LinkedHashMap<>();
    private final Map<UUID, CustomerAccount> viewed = new LinkedHashMap<>();
    private Customer existing;
    private Customer added;

    @Given("a Customer named {string} already has an account")
    public void existingCustomer(String name) {
        existing = customers.register(name);
    }

    @When("another Customer registers as {string}")
    public void register(String name) {
        added = customers.register(name);
    }

    @Then("the new Customer receives a different Customer ID and a separate account")
    public void checkIdentity() {
        assertThat(added.getCustomerId()).isNotNull().isNotEqualTo(existing.getCustomerId());
        assertThat(added.getAccount()).isNotNull().isNotSameAs(existing.getAccount());
        assertThat(customers.listCustomers()).containsExactlyInAnyOrder(existing, added);
    }

    @Then("the new account belongs to the new Customer and has a balance of {int}")
    public void checkNewAccount(int openingBalance) {
        assertThat(added.getAccount().getHolder()).isSameAs(added);
        assertThat(added.getAccount().accountBalance()).isEqualByComparingTo(BigDecimal.valueOf(openingBalance));
    }

    @Given("the following Customers have registered:")
    public void registerCustomers(DataTable table) {
        for (String name : table.asList(String.class)) {
            Customer customer = customers.register(name);
            registeredNames.put(customer.getCustomerId(), name);
        }
    }

    @When("each Customer views their account using the ID received at registration")
    public void viewAccounts() {
        for (UUID id : registeredNames.keySet()) {
            viewed.put(id, customers.findById(id).orElseThrow().getAccount());
        }
    }

    @Then("exactly {int} Customers have distinct IDs and distinct linked accounts")
    public void checkCustomerList(int count) {
        List<Customer> listed = customers.listCustomers();
        assertThat(listed).hasSize(count).extracting(Customer::getCustomerId)
                .doesNotContainNull().doesNotHaveDuplicates();
        assertThat(viewed.values()).hasSize(count).doesNotContainNull().doesNotHaveDuplicates();
        assertThat(listed).extracting(Customer::getAccount).containsExactlyInAnyOrderElementsOf(viewed.values());
    }

    @Then("each account displays its registered name, Customer ID and opening balance of {int}")
    public void checkAccountDetails(int openingBalance) {
        registeredNames.forEach((id, name) -> {
            CustomerAccount account = viewed.get(id);
            assertThat(account.getHolder().getCustomerId()).isEqualTo(id);
            assertThat(account.getHolder().getName()).isEqualTo(name);
            assertThat(account.accountBalance()).isEqualByComparingTo(BigDecimal.valueOf(openingBalance));
            assertThat(account.toString()).isEqualTo(name + " (" + id + "), balance: " + openingBalance);
            assertThat(customers.toString().lines().toList()).contains(account.toString());
        });
    }
}
