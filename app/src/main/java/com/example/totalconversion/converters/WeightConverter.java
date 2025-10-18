package com.example.totalconversion.converters;

import com.example.totalconversion.models.UnitInterface;
import com.example.totalconversion.models.length.LengthUnit;
import com.example.totalconversion.models.weight.WeightUnit;

import java.util.Map;

public class WeightConverter implements ConverterInterface {
    Map<WeightUnit, Double> toKilogram = Map.of(
            WeightUnit.GRAM, 0.001,
            WeightUnit.KILOGRAM, 1.0,
            WeightUnit.OUNCE, 0.0283495,
            WeightUnit.POUND, 0.453592,
            WeightUnit.TONNE, 1000.0,
            WeightUnit.STONE, 6.35029
    );
    @Override
    public String convert(UnitInterface to, UnitInterface from, double value) {
        return String.valueOf(value * toKilogram.get(to) / toKilogram.get(from));
    }
}
