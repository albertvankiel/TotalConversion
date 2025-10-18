package com.example.totalconversion.models.weight;

import com.example.totalconversion.models.UnitMeasurementInterface;
import com.example.totalconversion.models.length.LengthMeasurement;

import java.util.stream.Stream;

public enum WeightMeasurement implements UnitMeasurementInterface {
    IMPERIAL("Imperial"),
    METRIC("Metric");

    private final String label;

    WeightMeasurement(String label) {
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
