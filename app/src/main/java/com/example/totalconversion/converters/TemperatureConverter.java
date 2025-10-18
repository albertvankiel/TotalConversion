package com.example.totalconversion.converters;

import com.example.totalconversion.models.UnitInterface;
import com.example.totalconversion.models.UnitPairInterface;
import com.example.totalconversion.models.temperature.TemperatureUnit;
import com.example.totalconversion.models.temperature.TemperatureUnitPair;
import com.example.totalconversion.strategies.CelsiusToFahrenheit;
import com.example.totalconversion.strategies.CelsiusToKelvin;
import com.example.totalconversion.strategies.ConversionStrategyInterface;
import com.example.totalconversion.strategies.FahrenheitToCelsius;
import com.example.totalconversion.strategies.FahrenheitToKelvin;
import com.example.totalconversion.strategies.KelvinToCelsius;
import com.example.totalconversion.strategies.KelvinToFahrenheit;

import java.util.HashMap;

public class TemperatureConverter implements ConverterInterface {
    HashMap<UnitPairInterface, ConversionStrategyInterface> strategies = new HashMap<>();

    public TemperatureConverter() {
        this.strategies.put(new TemperatureUnitPair(TemperatureUnit.FAHRENHEIT, TemperatureUnit.CELSIUS), new FahrenheitToCelsius());
        this.strategies.put(new TemperatureUnitPair(TemperatureUnit.CELSIUS, TemperatureUnit.FAHRENHEIT), new CelsiusToFahrenheit());
        this.strategies.put(new TemperatureUnitPair(TemperatureUnit.CELSIUS, TemperatureUnit.KELVIN), new CelsiusToKelvin());
        this.strategies.put(new TemperatureUnitPair(TemperatureUnit.KELVIN, TemperatureUnit.CELSIUS), new KelvinToCelsius());
        this.strategies.put(new TemperatureUnitPair(TemperatureUnit.KELVIN, TemperatureUnit.FAHRENHEIT), new KelvinToFahrenheit());
        this.strategies.put(new TemperatureUnitPair(TemperatureUnit.FAHRENHEIT, TemperatureUnit.KELVIN), new FahrenheitToKelvin());
    }

    @Override
    public String convert(UnitInterface to, UnitInterface from, double value) {
        ConversionStrategyInterface strategy = this.strategies.get(new TemperatureUnitPair(to, from));
        if (strategy != null) {
            return strategy.convert(value);
        }
        return String.valueOf(value);
    }
}
