package com.example.totalconversion.strategies;

/**
 * Interface for conversions that require more complicated calculations.
 * Follows the strategy design pattern.
 */
public interface ConversionStrategyInterface {
    public String convert(double value);
}
