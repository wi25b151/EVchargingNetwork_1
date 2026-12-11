package org.example;

import java.util.List;

public class ElectricChargingStationNetwork {
    private final LocationManager locations = new LocationManager();
    private final ChargingStationManager stations = new ChargingStationManager();
    private final ChargingPointManager points = new ChargingPointManager();
    private final CustomerManager customers = new CustomerManager();

    public static void main(String[] args) {
        new ElectricChargingStationNetwork()
                .createLocations()
                .addStations()
                .addPoints()
                .registerCustomers()
                .printOverview();
    }

    private ElectricChargingStationNetwork createLocations() {
        List.of("Westbahnhof", "Hauptbahnhof", "Praterstern", "Floridsdorf", "Heiligenstadt",
                "Hietzing", "Ottakring", "Simmering", "Seestadt", "Karlsplatz").forEach(locations::create);
        return this;
    }

    private ElectricChargingStationNetwork addStations() {
        for (Location location : locations.listLocations()) {
            stations.add(location, location.getName() + " 1");
        }
        return this;
    }

    private ElectricChargingStationNetwork addPoints() {
        List<ChargingPointStatus> statuses = List.of(ChargingPointStatus.AVAILABLE,
                ChargingPointStatus.OCCUPIED, ChargingPointStatus.OUT_OF_ORDER);
        int stationIndex = 0;
        for (Location location : locations.listLocations()) {
            for (ChargingStation station : stations.stationsAt(location)) {
                int sampleSize = 2 + stationIndex % 4;
                for (int i = 0; i < sampleSize; i++) {
                    ChargingMode mode = i % 2 == 0 ? ChargingMode.AC : ChargingMode.DC;
                    points.add(station, mode, statuses.get(i % statuses.size()));
                }
                stationIndex++;
            }
        }
        return this;
    }

    private ElectricChargingStationNetwork registerCustomers() {
        List.of("Alex Sommer", "Maria Winter", "Robin Moser", "Sam Berger", "Nina Hofer")
                .forEach(customers::register);
        return this;
    }

    private void printOverview() {
        System.out.println("Locations");
        System.out.println(locations);
        System.out.println("Charging Stations");
        System.out.println(stations);
        System.out.println("Charging Points");
        System.out.println(points);
        System.out.println("Customer Accounts");
        System.out.println(customers);
    }
}
