package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

public class CustomerSteps {
    private CustomerManager customers;
    private final Map<UUID, String> registeredNames = new LinkedHashMap<>();
    private final Map<UUID, Customer> viewed = new LinkedHashMap<>();
    private Customer existing;
    private Customer added;

    @Given("a new network with no registered Customers")
    public void startNetwork() {
        customers = new CustomerManager();
        assertThat(customers.listCustomers()).isEmpty();
    }

    @Given("a Customer named {string} already has an account")
    public void existingCustomer(String name) {
        existing = customers.register(name);
    }

    @When("another Customer registers as {string}")
    public void register(String name) {
        added = customers.register(name);
    }

    @Then("both Customers named {string} can be found by their distinct Customer IDs")
    public void checkIdentity(String name) {
        assertThat(existing.getCustomerId()).isNotNull();
        assertThat(added.getCustomerId()).isNotNull().isNotEqualTo(existing.getCustomerId());
        assertThat(customers.listCustomers()).containsExactlyInAnyOrder(existing, added);
        for (Customer customer : List.of(existing, added)) {
            assertThat(customer.getName()).isEqualTo(name);
            assertThat(customers.findById(customer.getCustomerId())).contains(customer);
        }
    }

    @Then("the new Customer has an opening balance of {int}")
    public void checkNewBalance(int balance) {
        assertThat(added.accountBalance()).isEqualByComparingTo(BigDecimal.valueOf(balance));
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
            viewed.put(id, customers.findById(id).orElseThrow());
        }
    }

    @Then("exactly {int} Customers are listed with distinct Customer IDs")
    public void checkCustomerList(int count) {
        List<Customer> listed = customers.listCustomers();
        assertThat(listed).hasSize(count).extracting(Customer::getCustomerId)
                .doesNotContainNull().doesNotHaveDuplicates();
        assertThat(listed).containsExactlyInAnyOrderElementsOf(viewed.values());
    }

    @Then("each account displays its registered name, Customer ID and opening balance of {int}")
    public void checkAccountDetails(int balance) {
        List<String> expectedLines = new ArrayList<>();
        registeredNames.forEach((id, name) -> {
            Customer customer = viewed.get(id);
            assertThat(customer.getCustomerId()).isEqualTo(id);
            assertThat(customer.getName()).isEqualTo(name);
            assertThat(customer.accountBalance()).isEqualByComparingTo(BigDecimal.valueOf(balance));
            String line = name + " (" + id + "), balance: " + balance;
            assertThat(customer.toString()).isEqualTo(line);
            expectedLines.add(line);
        });
        assertThat(customers.toString().lines().toList()).containsExactlyInAnyOrderElementsOf(expectedLines);
    }
}
