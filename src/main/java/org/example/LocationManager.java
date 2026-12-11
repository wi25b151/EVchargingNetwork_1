package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LocationManager {
    private final List<Location> locations = new ArrayList<>();

    public Location create(String name) {
        Location location = new Location(name);
        locations.add(location);
        return location;
    }

    public List<Location> listLocations() {
        return List.copyOf(locations);
    }

    @Override
    public String toString() {
        return locations.stream().map(Location::toString).collect(Collectors.joining("\n"));
    }
}
