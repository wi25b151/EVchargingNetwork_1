package org.example;

import static org.example.ChargingMode.AC;
import static org.example.ChargingMode.DC;
import static org.example.ChargingPointStatus.AVAILABLE;
import static org.example.ChargingPointStatus.OCCUPIED;
import static org.example.ChargingPointStatus.OUT_OF_ORDER;

public class ElectricChargingStationNetwork {
    private final LocationManager locationManager = new LocationManager();
    private final ChargingStationManager stationManager = new ChargingStationManager();
    private final ChargingPointManager pointManager = new ChargingPointManager();
    private final CustomerManager customerManager = new CustomerManager();

    public static void main(String[] args) {
        new ElectricChargingStationNetwork()
                .addSampleSite("Westbahnhof", "West 1", AC, AVAILABLE, AVAILABLE, OUT_OF_ORDER)
                .addSampleSite("Hauptbahnhof", "Central 1", DC, OCCUPIED, AVAILABLE)
                .addSampleSite("Praterstern", "Park 1", AC, OUT_OF_ORDER, AVAILABLE, OCCUPIED, AVAILABLE)
                .addSampleSite("Floridsdorf", "North 1", DC, AVAILABLE, OCCUPIED, AVAILABLE, AVAILABLE, OCCUPIED)
                .addSampleSite("Heiligenstadt", "River 1", AC, OCCUPIED, AVAILABLE)
                .addSampleSite("Hietzing", "Garden 1", DC, AVAILABLE, AVAILABLE, OCCUPIED)
                .addSampleSite("Ottakring", "Market 1", AC, AVAILABLE, AVAILABLE, OCCUPIED, OUT_OF_ORDER)
                .addSampleSite("Simmering", "East 1", DC, OUT_OF_ORDER, AVAILABLE, AVAILABLE, OCCUPIED, AVAILABLE)
                .addSampleSite("Seestadt", "Lake 1", AC, AVAILABLE, OCCUPIED)
                .addSampleSite("Karlsplatz", "Opera 1", DC, OCCUPIED, AVAILABLE, OUT_OF_ORDER)
                .registerCustomers("Alex Sommer", "Maria Winter", "Robin Moser", "Sam Berger", "Nina Hofer")
                .printOverview();
    }

    private ElectricChargingStationNetwork addSampleSite(String locationName, String stationName,
                                                         ChargingMode mode, ChargingPointStatus... statuses) {
        Location site = locationManager.create(locationName);
        ChargingStation station = stationManager.add(site, stationName);
        for (ChargingPointStatus status : statuses) {
            pointManager.add(station, mode, status);
        }
        return this;
    }

    private ElectricChargingStationNetwork registerCustomers(String... names) {
        for (String name : names) {
            customerManager.register(name);
        }
        return this;
    }

    private void printOverview() {
        System.out.println("Locations");
        System.out.println(locationManager);
        System.out.println("Charging Stations");
        System.out.println(stationManager);
        System.out.println("Charging Points");
        System.out.println(pointManager);
        System.out.println("Customer Accounts");
        System.out.println(customerManager);
    }
}
