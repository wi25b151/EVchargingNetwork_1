package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ChargingPointManager {
    private final List<ChargingPoint> points = new ArrayList<>();

    public ChargingPoint createChargingPoint(ChargingStation station, ChargingMode mode, ChargingPointStatus status) {
        ChargingPoint point = new ChargingPoint(station, mode, status);
        points.add(point);
        return point;
    }

    public List<ChargingPoint> viewChargingPoints(ChargingStation station) {
        return points.stream().filter(point -> point.getStation().equals(station)).toList();
    }

    @Override
    public String toString() {
        return points.stream().map(ChargingPoint::toString).collect(Collectors.joining("\n"));
    }
}
