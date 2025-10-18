package com.example.totalconversion.strategies;

public class FahrenheitToCelsius implements ConversionStrategyInterface {
    @Override
    public String convert(double value) {
        double result = (value - 32) * 5/9;
        return String.valueOf(result);
    }
}
