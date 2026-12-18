@O2
Feature: Manage charging stations
  As the Owner, I want to manage Charging Stations so that each network site can be identified and maintained.

  Background:
    Given a new network with no Charging Stations

  @O2-M1
  Scenario: Create Charging Station
    As the Owner, I want to create a Charging Station with its name and site so that I can identify the physical site before installing points.
    When the Owner creates the Charging Station "Harbour North" at "Donaustadt"
    Then the station overview shows only "Harbour North" at "Donaustadt" with its assigned ID
    And the new station has no Charging Points

  @O2-M2
  Scenario: View Charging Stations
    As the Owner, I want to view all Charging Stations with their names and sites so that I can select the right station for administration.
    Given the following Charging Stations have been created:
      | Name      | Site          |
      | West 1    | Westbahnhof   |
      | Central 1 | Hauptbahnhof  |
      | Park 1    | Praterstern   |
      | North 1   | Floridsdorf   |
      | River 1   | Heiligenstadt |
      | Garden 1  | Hietzing      |
      | Market 1  | Ottakring     |
      | East 1    | Simmering     |
      | Lake 1    | Seestadt      |
      | Opera 1   | Karlsplatz    |
    When the Owner views all Charging Stations
    Then exactly 10 stations have their original IDs, names and sites
    And the station overview contains exactly one line for every created station
