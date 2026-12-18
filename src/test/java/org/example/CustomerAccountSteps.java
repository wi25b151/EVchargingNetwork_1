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

public class CustomerAccountSteps {
    private CustomerAccountManager accounts;
    private final Map<UUID, String> expectedNames = new LinkedHashMap<>();
    private final Map<UUID, CustomerAccount> viewed = new LinkedHashMap<>();
    private CustomerAccount existing;
    private CustomerAccount created;

    @Given("a new network with no Customer Accounts")
    public void startNetwork() {
        accounts = new CustomerAccountManager();
        assertThat(accounts.viewCustomerAccounts()).isEmpty();
    }

    @Given("a Customer named {string} already has an account")
    public void existingAccount(String name) {
        existing = accounts.createCustomerAccount(name);
    }

    @When("another Customer creates an account under the name {string}")
    public void createCustomerAccount(String name) {
        created = accounts.createCustomerAccount(name);
    }

    @Then("both Customers named {string} can be found by their distinct Customer IDs")
    public void checkIdentity(String name) {
        assertThat(existing.getCustomerId()).isNotNull();
        assertThat(created.getCustomerId()).isNotNull().isNotEqualTo(existing.getCustomerId());
        assertThat(accounts.viewCustomerAccounts()).containsExactlyInAnyOrder(existing, created);
        for (CustomerAccount account : List.of(existing, created)) {
            assertThat(account.getName()).isEqualTo(name);
            assertThat(accounts.viewCustomerAccount(account.getCustomerId())).contains(account);
        }
    }

    @Then("the new account has an opening balance of {int}")
    public void checkNewBalance(int balance) {
        assertThat(created.getBalance()).isEqualByComparingTo(BigDecimal.valueOf(balance));
    }

    @Given("accounts have been created for these Customers:")
    public void createAccounts(DataTable table) {
        for (String name : table.asList(String.class)) {
            CustomerAccount account = accounts.createCustomerAccount(name);
            expectedNames.put(account.getCustomerId(), name);
        }
    }

    @When("each Customer views their account using the assigned Customer ID")
    public void viewAccounts() {
        for (UUID id : expectedNames.keySet()) {
            viewed.put(id, accounts.viewCustomerAccount(id).orElseThrow());
        }
    }

    @Then("exactly {int} accounts are listed with distinct Customer IDs")
    public void checkAccountList(int count) {
        List<CustomerAccount> listed = accounts.viewCustomerAccounts();
        assertThat(listed).hasSize(count).extracting(CustomerAccount::getCustomerId)
                .doesNotContainNull().doesNotHaveDuplicates();
        assertThat(listed).containsExactlyInAnyOrderElementsOf(viewed.values());
    }

    @Then("each account displays its registered name, Customer ID and opening balance of {int}")
    public void checkAccountDetails(int balance) {
        List<String> expectedLines = new ArrayList<>();
        expectedNames.forEach((id, name) -> {
            CustomerAccount account = viewed.get(id);
            assertThat(account.getCustomerId()).isEqualTo(id);
            assertThat(account.getName()).isEqualTo(name);
            assertThat(account.getBalance()).isEqualByComparingTo(BigDecimal.valueOf(balance));
            String line = name + " (" + id + "), balance: " + balance;
            assertThat(account.toString()).isEqualTo(line);
            expectedLines.add(line);
        });
        assertThat(accounts.toString().split("\n", -1)).containsExactlyInAnyOrder(expectedLines.toArray(String[]::new));
    }
}
