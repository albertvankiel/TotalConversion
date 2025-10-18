package com.example.totalconversion.models;

/**
 * Represents unit of measurement such as centimeter, kilogram, fahrenheit etc.
 * A Unit defines a human readable label and the measurement system it belongs to.
 */
public interface UnitInterface {

    /**
     * Gets the human readable label.
     *
     * @return The human readable label.
     */
    public String getLabel();

    /**
     * Gets the measurement type the unit belongs to.
     *
     * @return The {@link UnitMeasurementInterface} describing the unit measurement.
     */
    public UnitMeasurementInterface getMeasurement();

    /**
     * Gets the unit type the unit belongs to (e.g. Metric or Imperial).
     *
     * @return The {@link UnitTypeInterface} describing the unit type.
     */
    public UnitTypeInterface getType();
}
