package org.example;

import static org.example.ChargingMode.AC;
import static org.example.ChargingMode.DC;
import static org.example.ChargingPointStatus.AVAILABLE;
import static org.example.ChargingPointStatus.OCCUPIED;
import static org.example.ChargingPointStatus.OUT_OF_ORDER;

public class ElectricChargingStationNetwork {
    private final ChargingStationManager stationManager = new ChargingStationManager();
    private final ChargingPointManager pointManager = new ChargingPointManager();
    private final CustomerAccountManager accountManager = new CustomerAccountManager();

    public static void main(String[] args) {
        new ElectricChargingStationNetwork()
                .createSampleStation("Westbahnhof", "West 1", AC, AVAILABLE, AVAILABLE, OUT_OF_ORDER)
                .createSampleStation("Hauptbahnhof", "Central 1", DC, OCCUPIED, AVAILABLE)
                .createSampleStation("Praterstern", "Park 1", AC, OUT_OF_ORDER, AVAILABLE, OCCUPIED, AVAILABLE)
                .createSampleStation("Floridsdorf", "North 1", DC, AVAILABLE, OCCUPIED, AVAILABLE, AVAILABLE, OCCUPIED)
                .createSampleStation("Heiligenstadt", "River 1", AC, OCCUPIED, AVAILABLE)
                .createSampleStation("Hietzing", "Garden 1", DC, AVAILABLE, AVAILABLE, OCCUPIED)
                .createSampleStation("Ottakring", "Market 1", AC, AVAILABLE, AVAILABLE, OCCUPIED, OUT_OF_ORDER)
                .createSampleStation("Simmering", "East 1", DC, OUT_OF_ORDER, AVAILABLE, AVAILABLE, OCCUPIED, AVAILABLE)
                .createSampleStation("Seestadt", "Lake 1", AC, AVAILABLE, OCCUPIED)
                .createSampleStation("Karlsplatz", "Opera 1", DC, OCCUPIED, AVAILABLE, OUT_OF_ORDER)
                .createCustomerAccounts("Alex Sommer", "Maria Winter", "Robin Moser", "Sam Berger", "Nina Hofer")
                .printOverview();
    }

    private ElectricChargingStationNetwork createSampleStation(String site, String name,
                                                               ChargingMode mode, ChargingPointStatus... statuses) {
        ChargingStation station = stationManager.createChargingStation(name, site);
        for (ChargingPointStatus status : statuses) {
            pointManager.createChargingPoint(station, mode, status);
        }
        return this;
    }

    private ElectricChargingStationNetwork createCustomerAccounts(String... names) {
        for (String name : names) {
            accountManager.createCustomerAccount(name);
        }
        return this;
    }

    private void printOverview() {
        System.out.println("Charging Stations");
        System.out.println(stationManager);
        System.out.println("Charging Points");
        System.out.println(pointManager);
        System.out.println("Customer Accounts");
        System.out.println(accountManager);
    }
}
