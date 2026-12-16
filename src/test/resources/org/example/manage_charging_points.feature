@O3
Feature: Manage charging points
  As the Owner, I want to manage Charging Points so that their charging modes and operating states can be
  tracked.

  Background:
    Given these Charging Stations already exist at their Locations:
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

  @O3-M1
  Scenario: Add a Charging Point to an existing Charging Station
    As the Owner, I want to add a Charging Point to a Charging Station and record its
    AC/DC Charging Mode and initial Charging Point Status so that the point is
    correctly defined from the start.
    When the Owner adds a "DC" Charging Point marked "OCCUPIED" to "Park 1"
    Then "Park 1" lists the new point with mode "DC" and status "OCCUPIED"
    And "West 1" still has no Charging Points

  @O3-M2
  Scenario: View the individual Charging Points of each station
    As the Owner, I want to view the Charging Points of a station with their modes
    and statuses so that I can identify individual usable charging endpoints.
    Given the following Charging Points are registered at the existing stations:
      | Station   | Count | Mode | Status       |
      | West 1    | 2     | AC   | AVAILABLE    |
      | West 1    | 1     | DC   | OUT_OF_ORDER |
      | Central 1 | 2     | DC   | OCCUPIED     |
      | Park 1    | 4     | AC   | OUT_OF_ORDER |
      | North 1   | 5     | DC   | AVAILABLE    |
      | River 1   | 2     | AC   | OCCUPIED     |
      | Garden 1  | 3     | DC   | AVAILABLE    |
      | Market 1  | 4     | AC   | AVAILABLE    |
      | East 1    | 5     | DC   | OUT_OF_ORDER |
      | Lake 1    | 2     | AC   | AVAILABLE    |
      | Opera 1   | 3     | DC   | OCCUPIED     |
    When the Owner views the Charging Points at each station
    Then each of the 10 stations lists between 2 and 5 Charging Points
    And all 33 point IDs are distinct and match the registered station, mode and status
    And "West 1" lists 2 points with mode "AC" and status "AVAILABLE"
