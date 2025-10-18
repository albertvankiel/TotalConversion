package com.example.totalconversion.strategies;

public class KelvinToCelsius implements ConversionStrategyInterface {
    @Override
    public String convert(double value) {
        return String.valueOf(value - 273.15);
    }
}
