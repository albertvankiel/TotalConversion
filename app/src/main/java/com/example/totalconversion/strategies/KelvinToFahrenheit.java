package com.example.totalconversion.strategies;

public class KelvinToFahrenheit implements ConversionStrategyInterface {
    @Override
    public String convert(double value) {
        double result = (value - 273.15) * 9/5 + 32;
        return String.valueOf(result);
    }
}
