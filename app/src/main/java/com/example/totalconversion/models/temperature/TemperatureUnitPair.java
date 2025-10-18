package com.example.totalconversion.models.temperature;

import com.example.totalconversion.models.UnitInterface;
import com.example.totalconversion.models.UnitPairInterface;

import java.util.Objects;

public class TemperatureUnitPair implements UnitPairInterface {

    public final UnitInterface to;
    public final UnitInterface from;

    public TemperatureUnitPair(UnitInterface to, UnitInterface from) {
        this.to = to;
        this.from = from;
    }
    @Override
    public UnitInterface to() {
        return this.to;
    }

    @Override
    public UnitInterface from() {
        return this.from;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TemperatureUnitPair)) return false;
        TemperatureUnitPair that = (TemperatureUnitPair) o;
        return from == that.from && to == that.to;
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, to);
    }
}
