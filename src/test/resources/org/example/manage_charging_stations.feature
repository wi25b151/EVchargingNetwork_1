@O2
Feature: Manage charging stations
  As the Owner, I want to manage Charging Stations at each Location so that the physical charging units are
  represented correctly.

  Background:
    Given these Locations exist before stations are added:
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

  @O2-M1
  Scenario: Add a second Charging Station to a selected Location
    As the Owner, I want to add a Charging Station directly to a selected Location so
    that the station is automatically associated with the correct site.
    Given "Westbahnhof" already has the Charging Station "West 1"
    When the Owner adds the Charging Station "West 2" to "Westbahnhof"
    Then "Westbahnhof" lists exactly "West 1" and "West 2" with distinct station IDs
    And "Hauptbahnhof" still has no Charging Stations

  @O2-M2
  Scenario: View ten Charging Stations by Location
    As the Owner, I want to view the Charging Stations belonging to each Location so
    that I can see which charging units are available at a site.
    Given these Charging Stations have been added to their Locations:
      | Location      | Station   |
      | Westbahnhof   | West 1    |
      | Hauptbahnhof  | Central 1 |
      | Praterstern   | Park 1    |
      | Floridsdorf   | North 1   |
      | Heiligenstadt | River 1   |
      | Hietzing      | Garden 1  |
      | Ottakring     | Market 1  |
      | Simmering     | East 1    |
      | Seestadt      | Lake 1    |
      | Karlsplatz    | Opera 1   |
    When the Owner views the Charging Stations at each Location
    Then the 10 Locations list exactly 10 distinct Charging Stations in total
    And each station is listed only at its registered Location with its original name
    And the station overview includes "Park 1 at Praterstern"
