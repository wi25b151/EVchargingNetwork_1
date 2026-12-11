@C1
Feature: Manage customer account
  As a Customer, I want to manage my Customer Account so that I can use the charging network with my own
  identity.

  @C1-M1
  Scenario: Receive a unique Customer ID and an account during registration
    As a Customer, I want to register a Customer Account and receive a unique
    Customer ID in the same process so that my charging activity can be assigned to
    me.
    Given a Customer named "Alex Sommer" already has an account
    When another Customer registers as "Alex Sommer"
    Then the new Customer receives a different Customer ID and a separate account
    And the new account belongs to the new Customer and has a balance of 0

  @C1-M2
  Scenario: View account details using the Customer IDs of five registered Customers
    As a Customer, I want to view the details of my Customer Account so that I can
    check the identity and information stored for me.
    Given the following Customers have registered:
      | Alex Sommer  |
      | Maria Winter |
      | Robin Moser  |
      | Sam Berger   |
      | Nina Hofer   |
    When each Customer views their account using the ID received at registration
    Then exactly 5 Customers have distinct IDs and distinct linked accounts
    And each account displays its registered name, Customer ID and opening balance of 0
