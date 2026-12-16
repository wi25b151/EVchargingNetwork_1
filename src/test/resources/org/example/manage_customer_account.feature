@C1
Feature: Manage customer account
  As a Customer, I want to manage my Customer Account so that I can use the charging network with my own
  identity.

  Background:
    Given a new network with no registered Customers

  @C1-M1
  Scenario: Register two Customers with the same name
    As a Customer, I want to register a Customer Account and receive a unique
    Customer ID in the same process so that my charging activity can be assigned to
    me.
    Given a Customer named "Alex Sommer" already has an account
    When another Customer registers as "Alex Sommer"
    Then both Customers named "Alex Sommer" can be found by their distinct Customer IDs
    And the new Customer has an opening balance of 0

  @C1-M2
  Scenario: View the account details of five registered Customers
    As a Customer, I want to view the details of my Customer Account so that I can
    check the identity and information stored for me.
    Given the following Customers have registered:
      | Alex Sommer  |
      | Maria Winter |
      | Robin Moser  |
      | Sam Berger   |
      | Nina Hofer   |
    When each Customer views their account using the ID received at registration
    Then exactly 5 Customers are listed with distinct Customer IDs
    And each account displays its registered name, Customer ID and opening balance of 0
