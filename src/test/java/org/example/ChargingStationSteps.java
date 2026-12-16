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

public class ChargingStationSteps {
    private final ChargingStationManager stations = new ChargingStationManager();
    private final Map<String, Location> sites = new LinkedHashMap<>();
    private final Map<Location, List<Tuple>> registered = new LinkedHashMap<>();
    private final Map<Location, List<ChargingStation>> listed = new LinkedHashMap<>();
    private ChargingStation added;

    @Given("these Locations exist before stations are added:")
    public void createLocations(DataTable table) {
        LocationManager locations = new LocationManager();
        for (String name : table.asList(String.class)) {
            sites.put(name, locations.create(name));
        }
    }

    @Given("{string} already has the Charging Station {string}")
    public void existingStation(String site, String name) {
        stations.add(sites.get(site), name);
    }

    @When("the Owner adds the Charging Station {string} to {string}")
    public void addStation(String name, String site) {
        added = stations.add(sites.get(site), name);
    }

    @Then("{string} lists exactly {string} and {string} with distinct station IDs")
    public void checkStations(String site, String first, String second) {
        Location location = sites.get(site);
        List<ChargingStation> result = stations.stationsAt(location);
        assertThat(result).extracting(ChargingStation::getName).containsExactlyInAnyOrder(first, second);
        assertThat(result).extracting(ChargingStation::getStationId).doesNotContainNull().doesNotHaveDuplicates();
        assertThat(result).contains(added).allSatisfy(station -> assertThat(station.getLocation()).isSameAs(location));
        assertThat(added.toString()).isEqualTo(second + " at " + site);
    }

    @Then("{string} still has no Charging Stations")
    public void checkEmptySite(String site) {
        assertThat(stations.stationsAt(sites.get(site))).isEmpty();
    }

    @Given("these Charging Stations have been added to their Locations:")
    public void registerStations(DataTable table) {
        for (Map<String, String> row : table.asMaps()) {
            Location site = sites.get(row.get("Location"));
            String name = row.get("Station");
            ChargingStation station = stations.add(site, name);
            registered.computeIfAbsent(site, key -> new ArrayList<>()).add(tuple(name, site, station.getStationId()));
        }
    }

    @When("the Owner views the Charging Stations at each Location")
    public void listByLocation() {
        for (Location site : sites.values()) {
            listed.put(site, stations.stationsAt(site));
        }
    }

    @Then("the {int} Locations list exactly {int} distinct Charging Stations in total")
    public void countStations(int siteCount, int stationCount) {
        assertThat(listed).hasSize(siteCount);
        List<UUID> ids = listed.values().stream().flatMap(List::stream).map(ChargingStation::getStationId).toList();
        assertThat(ids).hasSize(stationCount).doesNotContainNull().doesNotHaveDuplicates();
    }

    @Then("each station is listed only at its registered Location with its original name")
    public void checkAssignments() {
        listed.forEach((site, result) -> assertThat(result).as(site.getName())
                .extracting(ChargingStation::getName, ChargingStation::getLocation, ChargingStation::getStationId)
                .containsExactlyInAnyOrderElementsOf(registered.getOrDefault(site, List.of())));
    }

    @Then("the station overview includes {string}")
    public void checkOverview(String line) {
        assertThat(stations.toString().lines().toList()).contains(line);
    }
}
