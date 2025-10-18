package com.example.totalconversion.factories;

import android.content.Context;
import android.widget.ArrayAdapter;
import com.example.totalconversion.models.UnitType;
import com.example.totalconversion.models.UnitTypeInterface;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class UnitTypeSpinnerAdapterFactory implements SpinnerAdapterFactoryInterface {
    public static ArrayAdapter<UnitTypeInterface> createAdapter(Context context) {
        ArrayList<UnitTypeInterface> unitTypes = new ArrayList<>(UnitType.stream().collect(Collectors.toList()));

        return new ArrayAdapter<>(context, android.R.layout.simple_spinner_item, unitTypes);
    }
}
