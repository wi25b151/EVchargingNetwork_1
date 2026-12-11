package org.example;

import java.util.Objects;
import java.util.UUID;

public final class Location {
    private final UUID locationId = UUID.randomUUID();
    private final String name;

    Location(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    public UUID getLocationId() {
        return locationId;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " (" + locationId + ")";
    }
}
