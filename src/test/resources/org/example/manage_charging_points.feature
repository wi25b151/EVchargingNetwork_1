@O3
Feature: Manage charging points
  As the Owner, I want to manage Charging Points so that their charging modes and operating states can be
  tracked.

  @O3-M1
  Scenario: Add a DC Charging Point with its initial status
    As the Owner, I want to add a Charging Point to a Charging Station and record its
    AC/DC Charging Mode and initial Charging Point Status so that the point is
    correctly defined from the start.
    Given the Charging Station "West 1" is at "Westbahnhof"
    When the Owner adds a "DC" Charging Point marked "AVAILABLE" to that station
    Then "West 1" lists the new point with mode "DC" and status "AVAILABLE"

  @O3-M2
  Scenario: View the modes and statuses of two to five Charging Points per station
    As the Owner, I want to view the Charging Points of a station with their modes
    and statuses so that I can identify individual usable charging endpoints.
    Given the following Charging Points are registered in the sample network:
      | Location      | Station         | Mode/status of each point                                         |
      | Westbahnhof   | Westbahnhof 1   | AC/AVAILABLE DC/OCCUPIED                                          |
      | Hauptbahnhof  | Hauptbahnhof 1  | AC/AVAILABLE DC/OCCUPIED AC/OUT_OF_ORDER                          |
      | Praterstern   | Praterstern 1   | AC/AVAILABLE DC/OCCUPIED AC/OUT_OF_ORDER DC/AVAILABLE             |
      | Floridsdorf   | Floridsdorf 1   | AC/AVAILABLE DC/OCCUPIED AC/OUT_OF_ORDER DC/AVAILABLE AC/OCCUPIED |
      | Heiligenstadt | Heiligenstadt 1 | AC/AVAILABLE DC/OCCUPIED                                          |
      | Hietzing      | Hietzing 1      | AC/AVAILABLE DC/OCCUPIED AC/OUT_OF_ORDER                          |
      | Ottakring     | Ottakring 1     | AC/AVAILABLE DC/OCCUPIED AC/OUT_OF_ORDER DC/AVAILABLE             |
      | Simmering     | Simmering 1     | AC/AVAILABLE DC/OCCUPIED AC/OUT_OF_ORDER DC/AVAILABLE AC/OCCUPIED |
      | Seestadt      | Seestadt 1      | AC/AVAILABLE DC/OCCUPIED                                          |
      | Karlsplatz    | Karlsplatz 1    | AC/AVAILABLE DC/OCCUPIED AC/OUT_OF_ORDER                          |
    When the Owner views the Charging Points at each station
    Then each of the 10 stations lists between 2 and 5 Charging Points
    And the 33 distinct Charging Points match the modes and statuses shown for their station
