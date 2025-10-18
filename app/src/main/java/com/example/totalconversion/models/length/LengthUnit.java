package com.example.totalconversion.models.length;

import com.example.totalconversion.models.UnitInterface;
import com.example.totalconversion.models.UnitMeasurementInterface;
import com.example.totalconversion.models.UnitType;
import com.example.totalconversion.models.UnitTypeInterface;

import java.util.stream.Stream;

public enum LengthUnit implements UnitInterface {

    INCH(LengthMeasurement.IMPERIAL, "Inch", UnitType.LENGTH),
    HAND(LengthMeasurement.IMPERIAL, "Hand", UnitType.LENGTH),
    FOOT(LengthMeasurement.IMPERIAL, "Foot", UnitType.LENGTH),
    YARD(LengthMeasurement.IMPERIAL, "Yard", UnitType.LENGTH),
    MILE(LengthMeasurement.IMPERIAL, "Mile", UnitType.LENGTH),
    CENTIMETER(LengthMeasurement.METRIC, "Centimeter", UnitType.LENGTH),
    METER(LengthMeasurement.METRIC, "Meter", UnitType.LENGTH),
    KILOMETER(LengthMeasurement.METRIC, "Kilometer", UnitType.LENGTH);

    public final UnitMeasurementInterface measurement;
    public final String label;
    public final UnitTypeInterface type;

    LengthUnit(UnitMeasurementInterface measurement, String label, UnitTypeInterface type) {
        this.measurement = measurement;
        this.label = label;
        this.type = type;
    }

    @Override
    public UnitMeasurementInterface getMeasurement() {
        return this.measurement;
    }

    @Override
    public UnitTypeInterface getType() {
        return this.type;
    }

    public static Stream<LengthUnit> stream() {
        return Stream.of(LengthUnit.values());
    }

    @Override
    public String getLabel() {
        return this.label;
    }
}
