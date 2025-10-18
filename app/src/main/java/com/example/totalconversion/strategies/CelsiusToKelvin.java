package com.example.totalconversion.strategies;

public class CelsiusToKelvin implements ConversionStrategyInterface {
    @Override
    public String convert(double value) {
        return String.valueOf(value + 273.15);
    }
}
