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

import static org.assertj.core.api.Assertions.assertThat;

public class ChargingPointSteps {
    private final LocationManager locations = new LocationManager();
    private final ChargingStationManager stations = new ChargingStationManager();
    private final ChargingPointManager points = new ChargingPointManager();
    private final Map<ChargingStation, List<String>> expected = new LinkedHashMap<>();
    private final Map<ChargingStation, List<ChargingPoint>> listed = new LinkedHashMap<>();
    private ChargingStation selected;
    private ChargingPoint added;

    @Given("the Charging Station {string} is at {string}")
    public void selectStation(String station, String site) {
        selected = stations.add(locations.create(site), station);
    }

    @When("the Owner adds a {string} Charging Point marked {string} to that station")
    public void addPoint(String mode, String status) {
        added = points.add(selected, ChargingMode.valueOf(mode), ChargingPointStatus.valueOf(status));
    }

    @Then("{string} lists the new point with mode {string} and status {string}")
    public void checkNewPoint(String station, String mode, String status) {
        assertThat(points.pointsAt(selected)).containsExactly(added);
        assertThat(added.getStation().getName()).isEqualTo(station);
        assertThat(added.getMode().name()).isEqualTo(mode);
        assertThat(added.getStatus().name()).isEqualTo(status);
        assertThat(added.toString()).contains(added.getPointId().toString(), station, mode, status);
    }

    @Given("the following Charging Points are registered in the sample network:")
    public void registerPoints(DataTable table) {
        for (Map<String, String> row : table.asMaps()) {
            Location location = locations.create(row.get("Location"));
            ChargingStation station = stations.add(location, row.get("Station"));
            List<String> settings = List.of(row.get("Mode/status of each point").split(" "));
            expected.put(station, settings);
            for (String setting : settings) {
                String[] pair = setting.split("/");
                points.add(station, ChargingMode.valueOf(pair[0]), ChargingPointStatus.valueOf(pair[1]));
            }
        }
    }

    @When("the Owner views the Charging Points at each station")
    public void listByStation() {
        for (ChargingStation station : expected.keySet()) {
            listed.put(station, points.pointsAt(station));
        }
    }

    @Then("each of the {int} stations lists between {int} and {int} Charging Points")
    public void checkCounts(int count, int minimum, int maximum) {
        assertThat(listed).hasSize(count);
        for (List<ChargingPoint> stationPoints : listed.values()) {
            assertThat(stationPoints).hasSizeBetween(minimum, maximum);
        }
    }

    @Then("the {int} distinct Charging Points match the modes and statuses shown for their station")
    public void checkPointDetails(int count) {
        List<UUID> ids = new ArrayList<>();
        expected.forEach((station, settings) -> {
            List<ChargingPoint> stationPoints = listed.get(station);
            assertThat(stationPoints).allSatisfy(point -> assertThat(point.getStation()).isSameAs(station));
            assertThat(stationPoints).extracting(point -> point.getMode() + "/" + point.getStatus())
                    .containsExactlyInAnyOrderElementsOf(settings);
            stationPoints.forEach(point -> ids.add(point.getPointId()));
        });
        assertThat(ids).hasSize(count).doesNotContainNull().doesNotHaveDuplicates();
    }
}
