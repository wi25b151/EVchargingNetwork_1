@O1
Feature: Manage locations
  As the Owner, I want to manage charging locations so that I can organise the network by physical site.

  Background:
    Given a new network with no Locations

  @O1-M1
  Scenario: Create a named Location
    As the Owner, I want to create a Location with its name as part of the same action
    so that each physical site can be identified and managed in the network.
    When the Owner creates the Location "Westbahnhof"
    Then the only registered Location is "Westbahnhof" with a Location ID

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
    Then all 10 registered Locations are listed with distinct IDs
    And the overview shows each registered name with its original Location ID
