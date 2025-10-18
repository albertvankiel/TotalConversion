package com.example.totalconversion.factories;

import android.content.Context;
import android.widget.ArrayAdapter;

import com.example.totalconversion.models.UnitInterface;
import com.example.totalconversion.models.UnitMeasurementInterface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UnitSpinnerAdapterFactory implements SpinnerAdapterFactoryInterface {
    public static <T extends Enum<T> & UnitInterface> ArrayAdapter<UnitInterface> createAdapter(Context context, Class<T> unit) {
        T[] constants = unit.getEnumConstants();
        List<T> list = Arrays.stream(constants)
                .collect(Collectors.toList());

        List<UnitInterface> unitList = new ArrayList<>(list);

        return new ArrayAdapter<UnitInterface>(context, android.R.layout.simple_spinner_item, unitList);
    }
}
