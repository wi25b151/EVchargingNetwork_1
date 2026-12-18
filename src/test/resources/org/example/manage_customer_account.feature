@C1
Feature: Manage customer account
  As a Customer, I want to manage my Customer Account so that I can use the network under my own Customer ID.

  Background:
    Given a new network with no Customer Accounts

  @C1-M1
  Scenario: Create Customer Account
    As a Customer, I want to create a Customer Account and receive a Customer ID so that my charging activity can be assigned to me.
    Given a Customer named "Alex Sommer" already has an account
    When another Customer creates an account under the name "Alex Sommer"
    Then both Customers named "Alex Sommer" can be found by their distinct Customer IDs
    And the new account has an opening balance of 0

  @C1-M2
  Scenario: View Customer Account
    As a Customer, I want to view my Customer Account by Customer ID so that I can check my details and opening balance.
    Given accounts have been created for these Customers:
      | Alex Sommer  |
      | Maria Winter |
      | Robin Moser  |
      | Sam Berger   |
      | Nina Hofer   |
    When each Customer views their account using the assigned Customer ID
    Then exactly 5 accounts are listed with distinct Customer IDs
    And each account displays its registered name, Customer ID and opening balance of 0
