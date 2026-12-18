@O3
Feature: Manage charging points
  As the Owner, I want to manage Charging Points so that I know which bays each station offers.

  Background:
    Given these Charging Stations already exist:
      | Site          | Station   |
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
  Scenario: Create Charging Point
    As the Owner, I want to create a Charging Point at an existing Charging Station so that its mode and initial status are recorded together.
    When the Owner creates a "DC" Charging Point marked "OCCUPIED" at "Park 1"
    Then "Park 1" lists the new point with mode "DC" and status "OCCUPIED"
    And "West 1" still has no Charging Points

  @O3-M2
  Scenario: View Charging Points
    As the Owner, I want to view the Charging Points at each Charging Station so that I can check their modes and operating states.
    Given the following Charging Points have been created at those stations:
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
    And every created point has a distinct ID and its expected station, mode and status
    And "West 1" lists 2 points with mode "AC" and status "AVAILABLE"
    And the point overview contains exactly one line for every created point
