package org.example;

import java.util.Objects;
import java.util.UUID;

public final class ChargingStation {
    private final UUID stationId = UUID.randomUUID();
    private final Location location;
    private final String name;

    ChargingStation(Location location, String name) {
        this.location = Objects.requireNonNull(location, "location");
        this.name = Objects.requireNonNull(name, "name");
    }

    public UUID getStationId() {
        return stationId;
    }

    public Location getLocation() {
        return location;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " at " + location.getName();
    }
}
