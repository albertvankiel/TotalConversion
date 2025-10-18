package com.example.totalconversion.converters;

import com.example.totalconversion.models.UnitInterface;
import com.example.totalconversion.models.length.LengthUnit;

/**
 * Used for converting one type of unit to another.
 */
public interface ConverterInterface {
    public String convert(UnitInterface to, UnitInterface from, double value);
}
