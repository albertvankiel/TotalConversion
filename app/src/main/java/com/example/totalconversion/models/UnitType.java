package com.example.totalconversion.models;

import java.util.stream.Stream;

public enum UnitType implements UnitTypeInterface {
    LENGTH("Length"),
    WEIGHT("Weight"),
    TEMPERATURE("Temperature");

    public final String label;

    UnitType(String label) {
        this.label = label;
    }

    @Override
    public String label() {
        return this.label;
    }

    public static Stream<UnitType> stream() {
        return Stream.of(UnitType.values());
    }
}
