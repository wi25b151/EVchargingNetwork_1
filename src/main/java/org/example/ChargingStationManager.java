package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ChargingStationManager {
    private final List<ChargingStation> stations = new ArrayList<>();

    public ChargingStation createChargingStation(String name, String site) {
        ChargingStation station = new ChargingStation(name, site);
        stations.add(station);
        return station;
    }

    public List<ChargingStation> viewChargingStations() {
        return List.copyOf(stations);
    }

    @Override
    public String toString() {
        return stations.stream().map(ChargingStation::toString).collect(Collectors.joining("\n"));
    }
}
