package com.example.totalconversion.models.length;

import com.example.totalconversion.models.UnitMeasurementInterface;

import java.util.stream.Stream;

public enum LengthMeasurement implements UnitMeasurementInterface {
    IMPERIAL("Imperial"),
    METRIC("Metric");

    private final String label;

    LengthMeasurement(String label) {
        this.label = label;
    }

    @Override
    public String label() {
        return this.label;
    }

    public static Stream<LengthMeasurement> stream() {
        return Stream.of(LengthMeasurement.values());
    }
}
