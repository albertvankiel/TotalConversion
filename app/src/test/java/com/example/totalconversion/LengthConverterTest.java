package com.example.totalconversion;

import com.example.totalconversion.converters.LengthConverter;
import com.example.totalconversion.models.length.LengthUnit;
import static org.junit.Assert.assertEquals;


import org.junit.Test;

public class LengthConverterTest {

    private final LengthConverter lengthConverter;

    public LengthConverterTest() {
        this.lengthConverter = new LengthConverter();
    }

    @Test
    public void testInchToMeter() {
        String result = this.lengthConverter.convert(LengthUnit.INCH, LengthUnit.METER, 10.0);
        double value = Double.parseDouble(result);

        assertEquals(0.254, value, 0.0001);
    }

    @Test
    public void testFootToMeter() {
        String result = this.lengthConverter.convert(LengthUnit.FOOT, LengthUnit.METER, 10.0);
        double value = Double.parseDouble(result);

        assertEquals(3.048, value, 0.0001);
    }

    @Test
    public void testYardToMeter() {
        String result = this.lengthConverter.convert(LengthUnit.YARD, LengthUnit.METER, 10.0);
        double value = Double.parseDouble(result);

        assertEquals(9.144, value, 0.0001);
    }

    @Test
    public void testMileToMeter() {
        String result = this.lengthConverter.convert(LengthUnit.MILE, LengthUnit.METER, 10.0);
        double value = Double.parseDouble(result);

        assertEquals(16093.4, value, 0.0001);
    }
}
