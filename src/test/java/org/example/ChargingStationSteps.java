package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.assertj.core.groups.Tuple;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

public class ChargingStationSteps {
    private ChargingStationManager stations;
    private final ChargingPointManager points = new ChargingPointManager();
    private final List<Tuple> expectedStations = new ArrayList<>();
    private final List<String> expectedLines = new ArrayList<>();
    private ChargingStation created;
    private List<ChargingStation> viewed;

    @Given("a new network with no Charging Stations")
    public void startNetwork() {
        stations = new ChargingStationManager();
        assertThat(stations.viewChargingStations()).isEmpty();
    }

    @When("the Owner creates the Charging Station {string} at {string}")
    public void createStation(String name, String site) {
        created = stations.createChargingStation(name, site);
    }

    @Then("the station overview shows only {string} at {string} with its assigned ID")
    public void checkCreatedStation(String name, String site) {
        assertThat(created.getStationId()).isNotNull();
        assertThat(created.getName()).isEqualTo(name);
        assertThat(created.getSite()).isEqualTo(site);
        assertThat(stations.viewChargingStations()).containsExactly(created);
        String line = name + " (" + created.getStationId() + ") at " + site;
        assertThat(created.toString()).isEqualTo(line);
        assertThat(stations.toString()).isEqualTo(line);
    }

    @Then("the new station has no Charging Points")
    public void checkEmptyStation() {
        assertThat(points.viewChargingPoints(created)).isEmpty();
    }

    @Given("the following Charging Stations have been created:")
    public void createStations(DataTable table) {
        for (Map<String, String> row : table.asMaps()) {
            String name = row.get("Name");
            String site = row.get("Site");
            ChargingStation station = stations.createChargingStation(name, site);
            expectedStations.add(tuple(station.getStationId(), name, site));
            expectedLines.add(name + " (" + station.getStationId() + ") at " + site);
        }
    }

    @When("the Owner views all Charging Stations")
    public void viewStations() {
        viewed = stations.viewChargingStations();
    }

    @Then("exactly {int} stations have their original IDs, names and sites")
    public void checkStations(int count) {
        assertThat(viewed).hasSize(count).extracting(ChargingStation::getStationId)
                .doesNotContainNull().doesNotHaveDuplicates();
        assertThat(viewed).extracting(ChargingStation::getStationId, ChargingStation::getName, ChargingStation::getSite)
                .containsExactlyInAnyOrderElementsOf(expectedStations);
    }

    @Then("the station overview contains exactly one line for every created station")
    public void checkOverview() {
        assertThat(stations.toString().split("\n", -1)).containsExactlyInAnyOrder(expectedLines.toArray(String[]::new));
    }
}
