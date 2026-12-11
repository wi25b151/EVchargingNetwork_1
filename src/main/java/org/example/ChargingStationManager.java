package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ChargingStationManager {
    private final List<ChargingStation> stations = new ArrayList<>();

    public ChargingStation add(Location site, String name) {
        ChargingStation station = new ChargingStation(site, name);
        stations.add(station);
        return station;
    }

    public List<ChargingStation> stationsAt(Location site) {
        return stations.stream().filter(station -> station.getLocation().equals(site)).toList();
    }

    @Override
    public String toString() {
        return stations.stream().map(ChargingStation::toString).collect(Collectors.joining("\n"));
    }
}
