package com.example.totalconversion.models.temperature;

import com.example.totalconversion.models.UnitInterface;
import com.example.totalconversion.models.UnitMeasurementInterface;
import com.example.totalconversion.models.UnitType;
import com.example.totalconversion.models.UnitTypeInterface;

public enum TemperatureUnit implements UnitInterface {
    KELVIN("Kelvin", TemperatureMeasurement.SI, UnitType.TEMPERATURE),
    CELSIUS("Celsius", TemperatureMeasurement.METRIC, UnitType.TEMPERATURE),
    FAHRENHEIT("Farenheit", TemperatureMeasurement.IMPERIAL, UnitType.TEMPERATURE);
    private final String label;
    private final UnitMeasurementInterface measurement;
    private final UnitTypeInterface type;

    TemperatureUnit(String label, UnitMeasurementInterface measurement, UnitTypeInterface type) {
        this.label = label;
        this.measurement = measurement;
        this.type = type;
    }

    @Override
    public String getLabel() {
        return this.label;
    }

    @Override
    public UnitMeasurementInterface getMeasurement() {
        return this.measurement;
    }

    @Override
    public UnitTypeInterface getType() {
        return this.type;
    }
}
