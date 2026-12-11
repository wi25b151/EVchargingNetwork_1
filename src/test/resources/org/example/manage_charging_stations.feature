@O2
Feature: Manage charging stations
  As the Owner, I want to manage Charging Stations at each Location so that the physical charging units are
  represented correctly.

  @O2-M1
  Scenario: Add a second Charging Station to a selected Location
    As the Owner, I want to add a Charging Station directly to a selected Location so
    that the station is automatically associated with the correct site.
    Given the Location "Westbahnhof" already has the Charging Station "West 1"
    When the Owner adds the Charging Station "West 2" to the selected Location
    Then "West 2" belongs to "Westbahnhof" alongside "West 1"

  @O2-M2
  Scenario: View ten Charging Stations by Location
    As the Owner, I want to view the Charging Stations belonging to each Location so
    that I can see which charging units are available at a site.
    Given these Charging Stations have been added to their Locations:
      | Location      | Station         |
      | Westbahnhof   | Westbahnhof 1   |
      | Hauptbahnhof  | Hauptbahnhof 1  |
      | Praterstern   | Praterstern 1   |
      | Floridsdorf   | Floridsdorf 1   |
      | Heiligenstadt | Heiligenstadt 1 |
      | Hietzing      | Hietzing 1      |
      | Ottakring     | Ottakring 1     |
      | Simmering     | Simmering 1     |
      | Seestadt      | Seestadt 1      |
      | Karlsplatz    | Karlsplatz 1    |
    When the Owner views the Charging Stations at each Location
    Then exactly 10 distinct Charging Stations are listed across 10 Locations
    And each Location lists only the Charging Station named for it in the table
