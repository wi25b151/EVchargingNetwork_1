@O1
Feature: Manage locations
  As the Owner, I want to manage charging locations so that I can organise the network by physical site.

  @O1-M1
  Scenario: Create a named Location
    As the Owner, I want to create a Location with its name as part of the same action
    so that each physical site can be identified and managed in the network.
    Given the location list is empty
    When the Owner creates the Location "Westbahnhof"
    Then the registered Location has the name "Westbahnhof"

  @O1-M2
  Scenario: View ten registered Locations by name
    As the Owner, I want to view the registered Locations and their names so that I
    can select the correct site for further administration.
    Given the following Locations have been registered:
      | Westbahnhof   |
      | Hauptbahnhof  |
      | Praterstern   |
      | Floridsdorf   |
      | Heiligenstadt |
      | Hietzing      |
      | Ottakring     |
      | Simmering     |
      | Seestadt      |
      | Karlsplatz    |
    When the Owner lists the Locations
    Then exactly 10 distinct Locations are listed with their registered names
    And the location overview displays each registered name with its Location ID
