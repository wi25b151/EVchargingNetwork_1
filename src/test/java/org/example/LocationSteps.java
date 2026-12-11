package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LocationSteps {
    private final LocationManager locations = new LocationManager();
    private List<String> names;
    private List<Location> listed;
    private Location created;

    @Given("the location list is empty")
    public void emptyList() {
        assertThat(locations.listLocations()).isEmpty();
    }

    @When("the Owner creates the Location {string}")
    public void create(String name) {
        created = locations.create(name);
    }

    @Then("the registered Location has the name {string}")
    public void checkName(String name) {
        assertThat(locations.listLocations()).containsExactly(created);
        assertThat(created.getName()).isEqualTo(name);
        assertThat(created.getLocationId()).isNotNull();
    }

    @Given("the following Locations have been registered:")
    public void registerLocations(DataTable table) {
        names = table.asList(String.class);
        names.forEach(locations::create);
    }

    @When("the Owner lists the Locations")
    public void listLocations() {
        listed = locations.listLocations();
    }

    @Then("exactly {int} distinct Locations are listed with their registered names")
    public void checkLocations(int count) {
        assertThat(listed).hasSize(count).extracting(Location::getName)
                .containsExactlyInAnyOrderElementsOf(names);
        assertThat(listed).extracting(Location::getLocationId).doesNotContainNull().doesNotHaveDuplicates();
    }

    @Then("the location overview displays each registered name with its Location ID")
    public void checkOverview() {
        List<String> expected = listed.stream()
                .map(location -> location.getName() + " (" + location.getLocationId() + ")")
                .toList();
        assertThat(locations.toString().lines().toList()).containsExactlyInAnyOrderElementsOf(expected);
    }
}
