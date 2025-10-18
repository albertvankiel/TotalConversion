package com.example.totalconversion.strategies;

public class CelsiusToFahrenheit implements ConversionStrategyInterface {
    @Override
    public String convert(double value) {
        double result = (value * 9/5) + 32;
        return String.valueOf(result);
    }
}
