package org.example;

import java.util.Objects;
import java.util.UUID;

public final class ChargingStation {
    private final UUID stationId = UUID.randomUUID();
    private final String site;
    private final String name;

    ChargingStation(String name, String site) {
        this.site = Objects.requireNonNull(site, "site");
        this.name = Objects.requireNonNull(name, "name");
    }

    public UUID getStationId() {
        return stationId;
    }

    public String getSite() {
        return site;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " (" + stationId + ") at " + site;
    }
}
