package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.assertj.core.groups.Tuple;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

public class ChargingPointSteps {
    private final ChargingPointManager points = new ChargingPointManager();
    private final Map<String, ChargingStation> stations = new LinkedHashMap<>();
    private final Map<ChargingStation, List<Tuple>> registered = new LinkedHashMap<>();
    private final Map<ChargingStation, List<ChargingPoint>> listed = new LinkedHashMap<>();
    private ChargingPoint added;

    @Given("these Charging Stations already exist at their Locations:")
    public void createStations(DataTable table) {
        LocationManager locations = new LocationManager();
        ChargingStationManager manager = new ChargingStationManager();
        Map<String, Location> sites = new LinkedHashMap<>();
        for (Map<String, String> row : table.asMaps()) {
            Location site = sites.computeIfAbsent(row.get("Location"), locations::create);
            String name = row.get("Station");
            stations.put(name, manager.add(site, name));
        }
    }

    @When("the Owner adds a {string} Charging Point marked {string} to {string}")
    public void addPoint(String mode, String status, String station) {
        added = points.add(stations.get(station), ChargingMode.valueOf(mode), ChargingPointStatus.valueOf(status));
    }

    @Then("{string} lists the new point with mode {string} and status {string}")
    public void checkNewPoint(String name, String mode, String status) {
        ChargingStation station = stations.get(name);
        assertThat(points.pointsAt(station)).containsExactly(added);
        assertThat(added.getStation()).isSameAs(station);
        assertThat(added.getPointId()).isNotNull();
        assertThat(added.getMode().name()).isEqualTo(mode);
        assertThat(added.getStatus().name()).isEqualTo(status);
        String line = added.getPointId() + " at " + name + ": " + mode + " " + status;
        assertThat(added.toString()).isEqualTo(line);
        assertThat(points.toString()).isEqualTo(line);
    }

    @Then("{string} still has no Charging Points")
    public void checkEmptyStation(String name) {
        assertThat(points.pointsAt(stations.get(name))).isEmpty();
    }

    @Given("the following Charging Points are registered at the existing stations:")
    public void registerPoints(DataTable table) {
        for (Map<String, String> row : table.asMaps()) {
            ChargingStation station = stations.get(row.get("Station"));
            ChargingMode mode = ChargingMode.valueOf(row.get("Mode"));
            ChargingPointStatus status = ChargingPointStatus.valueOf(row.get("Status"));
            int count = Integer.parseInt(row.get("Count"));
            List<Tuple> expected = registered.computeIfAbsent(station, key -> new ArrayList<>());
            for (int i = 0; i < count; i++) {
                ChargingPoint point = points.add(station, mode, status);
                expected.add(tuple(point.getPointId(), station, mode, status));
            }
        }
    }

    @When("the Owner views the Charging Points at each station")
    public void listByStation() {
        for (ChargingStation station : stations.values()) {
            listed.put(station, points.pointsAt(station));
        }
    }

    @Then("each of the {int} stations lists between {int} and {int} Charging Points")
    public void checkCounts(int count, int minimum, int maximum) {
        assertThat(listed).hasSize(count);
        listed.forEach((station, result) -> assertThat(result).as(station.getName()).hasSizeBetween(minimum, maximum));
    }

    @Then("all {int} point IDs are distinct and match the registered station, mode and status")
    public void checkPointDetails(int count) {
        List<UUID> ids = new ArrayList<>();
        listed.forEach((station, result) -> {
            assertThat(result).as(station.getName())
                    .extracting(ChargingPoint::getPointId, ChargingPoint::getStation,
                            ChargingPoint::getMode, ChargingPoint::getStatus)
                    .containsExactlyInAnyOrderElementsOf(registered.get(station));
            result.forEach(point -> ids.add(point.getPointId()));
        });
        assertThat(ids).hasSize(count).doesNotContainNull().doesNotHaveDuplicates();
    }

    @Then("{string} lists {int} points with mode {string} and status {string}")
    public void checkPointGroup(String name, int count, String mode, String status) {
        assertThat(listed.get(stations.get(name)))
                .filteredOn(ChargingPoint::getMode, ChargingMode.valueOf(mode))
                .filteredOn(ChargingPoint::getStatus, ChargingPointStatus.valueOf(status))
                .hasSize(count);
    }
}
