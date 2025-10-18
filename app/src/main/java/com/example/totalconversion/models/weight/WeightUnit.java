package com.example.totalconversion.models.weight;

import com.example.totalconversion.models.UnitInterface;
import com.example.totalconversion.models.UnitMeasurementInterface;
import com.example.totalconversion.models.UnitType;
import com.example.totalconversion.models.UnitTypeInterface;

public enum WeightUnit implements UnitInterface {

    GRAM("Gram", WeightMeasurement.METRIC, UnitType.WEIGHT),

    KILOGRAM("Kilogram", WeightMeasurement.METRIC, UnitType.WEIGHT),

    OUNCE("Ounce", WeightMeasurement.IMPERIAL, UnitType.WEIGHT),

    POUND("Pound", WeightMeasurement.IMPERIAL, UnitType.WEIGHT),

    STONE("Stone", WeightMeasurement.IMPERIAL, UnitType.WEIGHT),

    TONNE("Tonne", WeightMeasurement.METRIC, UnitType.WEIGHT);

    public String label;

    public UnitMeasurementInterface measurement;

    public UnitTypeInterface type;

    WeightUnit(String label, UnitMeasurementInterface measurement, UnitTypeInterface type) {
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
