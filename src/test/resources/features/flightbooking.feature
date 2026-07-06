Feature: Open Clear trip and Book a Flight

  Scenario Outline: Search flight between two cities with round trip "<is_round_trip>"
    Given User launches ClearTrip application
    And User selects "<is_round_trip>"
    When User enters source as "<source>"
    And User enters destination as "<destination>"
    And User clicks Search Flights
    Then Flight search results should be displayed as per "<is_round_trip>"
    Examples:
      | source | destination | is_round_trip |
      | BOM    | HYD         | true          |
      | BLR    | HYD         | false         |