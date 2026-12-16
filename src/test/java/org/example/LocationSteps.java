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

public class LocationSteps {
    private LocationManager locations;
    private Location created;
    private List<Location> listed;
    private final Map<UUID, String> registered = new LinkedHashMap<>();

    @Given("a new network with no Locations")
    public void startNetwork() {
        locations = new LocationManager();
        assertThat(locations.listLocations()).isEmpty();
    }

    @When("the Owner creates the Location {string}")
    public void createLocation(String name) {
        created = locations.create(name);
    }

    @Then("the only registered Location is {string} with a Location ID")
    public void checkLocation(String name) {
        assertThat(created.getLocationId()).isNotNull();
        assertThat(created.getName()).isEqualTo(name);
        assertThat(locations.listLocations()).containsExactly(created);
        assertThat(created.toString()).isEqualTo(name + " (" + created.getLocationId() + ")");
    }

    @Given("the following Locations have been registered:")
    public void registerLocations(DataTable table) {
        for (String name : table.asList(String.class)) {
            Location location = locations.create(name);
            registered.put(location.getLocationId(), name);
        }
    }

    @When("the Owner lists the Locations")
    public void listLocations() {
        listed = locations.listLocations();
    }

    @Then("all {int} registered Locations are listed with distinct IDs")
    public void checkLocations(int count) {
        assertThat(listed).hasSize(count).extracting(Location::getLocationId)
                .doesNotContainNull().doesNotHaveDuplicates();
        for (Location location : listed) {
            assertThat(registered).containsEntry(location.getLocationId(), location.getName());
        }
    }

    @Then("the overview shows each registered name with its original Location ID")
    public void checkOverview() {
        List<String> expectedLines = new ArrayList<>();
        registered.forEach((id, name) -> expectedLines.add(name + " (" + id + ")"));
        assertThat(locations.toString().lines().toList()).containsExactlyInAnyOrderElementsOf(expectedLines);
    }
}
