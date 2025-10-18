package com.example.totalconversion.converters;

import com.example.totalconversion.models.UnitInterface;
import com.example.totalconversion.models.length.LengthUnit;
import java.util.Map;

public class LengthConverter implements ConverterInterface {

    Map<LengthUnit, Double> conversionMap = Map.of(
            LengthUnit.INCH, 0.0254,
            LengthUnit.FOOT, 0.3048,
            LengthUnit.YARD, 0.9144,
            LengthUnit.MILE, 1609.34,
            LengthUnit.CENTIMETER, 0.01,
            LengthUnit.METER, 1.0,
            LengthUnit.KILOMETER, 1000.0,
            LengthUnit.HAND, 0.1016
    );

    @Override
    public String convert(UnitInterface to, UnitInterface from, double value) {
        return String.valueOf(value * conversionMap.get(to) / conversionMap.get(from));
    }
}
