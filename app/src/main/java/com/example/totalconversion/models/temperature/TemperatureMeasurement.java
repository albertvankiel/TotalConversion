package com.example.totalconversion.models.temperature;

import com.example.totalconversion.models.UnitMeasurementInterface;

public enum TemperatureMeasurement implements UnitMeasurementInterface {
    IMPERIAL("Imperial"),
    METRIC("Metric"),
    SI("Si");

    public final String label;

    TemperatureMeasurement(String label) {
        this.label = label;
    }

    @Override
    public String label() {
        return this.label;
    }
}
