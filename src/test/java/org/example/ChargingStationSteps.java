package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class ChargingStationSteps {
    private final LocationManager locations = new LocationManager();
    private final ChargingStationManager stations = new ChargingStationManager();
    private final Map<Location, String> expected = new LinkedHashMap<>();
    private final Map<Location, List<ChargingStation>> listed = new LinkedHashMap<>();
    private Location selected;
    private ChargingStation added;

    @Given("the Location {string} already has the Charging Station {string}")
    public void existingStation(String location, String station) {
        selected = locations.create(location);
        stations.add(selected, station);
    }

    @When("the Owner adds the Charging Station {string} to the selected Location")
    public void addStation(String name) {
        added = stations.add(selected, name);
    }

    @Then("{string} belongs to {string} alongside {string}")
    public void checkNewStation(String name, String location, String existing) {
        assertThat(added.getName()).isEqualTo(name);
        assertThat(added.getLocation()).isSameAs(selected);
        assertThat(added.getLocation().getName()).isEqualTo(location);
        assertThat(stations.stationsAt(selected)).extracting(ChargingStation::getName)
                .containsExactlyInAnyOrder(existing, name);
    }

    @Given("these Charging Stations have been added to their Locations:")
    public void registerStations(DataTable table) {
        for (Map<String, String> row : table.asMaps()) {
            Location location = locations.create(row.get("Location"));
            String name = row.get("Station");
            stations.add(location, name);
            expected.put(location, name);
        }
    }

    @When("the Owner views the Charging Stations at each Location")
    public void listByLocation() {
        for (Location location : locations.listLocations()) {
            listed.put(location, stations.stationsAt(location));
        }
    }

    @Then("exactly {int} distinct Charging Stations are listed across {int} Locations")
    public void checkCounts(int stationCount, int locationCount) {
        assertThat(listed).hasSize(locationCount);
        List<ChargingStation> all = new ArrayList<>();
        listed.values().forEach(all::addAll);
        assertThat(all).hasSize(stationCount).extracting(ChargingStation::getStationId)
                .doesNotContainNull().doesNotHaveDuplicates();
    }

    @Then("each Location lists only the Charging Station named for it in the table")
    public void checkAssignments() {
        expected.forEach((location, name) -> {
            assertThat(listed.get(location)).singleElement().satisfies(station -> {
                assertThat(station.getName()).isEqualTo(name);
                assertThat(station.getLocation()).isSameAs(location);
                assertThat(station.toString()).isEqualTo(name + " at " + location.getName());
            });
        });
    }
}
