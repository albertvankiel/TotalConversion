package com.example.totalconversion.strategies;

public class FahrenheitToKelvin implements ConversionStrategyInterface {
    @Override
    public String convert(double value) {
        double result = (value - 32) * 5/9 + 273.15;
        return String.valueOf(result);
    }
}
