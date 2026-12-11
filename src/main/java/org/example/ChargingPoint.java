package org.example;

import java.util.Objects;
import java.util.UUID;

public final class ChargingPoint {
    private final UUID pointId = UUID.randomUUID();
    private final ChargingStation station;
    private final ChargingMode mode;
    private final ChargingPointStatus status;

    ChargingPoint(ChargingStation station, ChargingMode mode, ChargingPointStatus status) {
        this.station = Objects.requireNonNull(station, "station");
        this.mode = Objects.requireNonNull(mode, "mode");
        this.status = Objects.requireNonNull(status, "status");
    }

    public UUID getPointId() {
        return pointId;
    }

    public ChargingStation getStation() {
        return station;
    }

    public ChargingMode getMode() {
        return mode;
    }

    public ChargingPointStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return pointId + " at " + station.getName() + ": " + mode + " " + status;
    }
}
