package com.example.totalconversion;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.totalconversion.converters.TemperatureConverter;
import com.example.totalconversion.converters.WeightConverter;
import com.example.totalconversion.factories.UnitSpinnerAdapterFactory;
import com.example.totalconversion.factories.UnitTypeSpinnerAdapterFactory;
import com.example.totalconversion.models.UnitType;
import com.example.totalconversion.models.length.LengthUnit;
import com.example.totalconversion.models.UnitInterface;
import com.example.totalconversion.models.UnitTypeInterface;
import com.example.totalconversion.converters.LengthConverter;
import com.example.totalconversion.converters.ConverterInterface;
import com.example.totalconversion.models.temperature.TemperatureUnit;
import com.example.totalconversion.models.weight.WeightUnit;
import com.example.totalconversion.utils.ShareUtil;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements ActivityInterface {

    Spinner rightSpinner, leftSpinner, typeSpinner;
    ConverterInterface converter;
    UnitSpinnerAdapterFactory spinnerAdapterFactory;
    UnitTypeSpinnerAdapterFactory unitTypeSpinnerAdapterFactory;
    EditText leftEdit, rightEdit;
    ArrayAdapter<UnitTypeInterface> typeAdapter;
    ArrayAdapter<UnitInterface> leftAdapter, rightAdapter;
    Button shareButton;
    ShareUtil shareUtil;
    NavigationView navigationView;

    /**
     * Constructor.
     */
    public MainActivity() {
        this.spinnerAdapterFactory = new UnitSpinnerAdapterFactory();
        this.unitTypeSpinnerAdapterFactory = new UnitTypeSpinnerAdapterFactory();
        this.shareUtil = new ShareUtil();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        buildUI();

        setEventListeners();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.drawer_menu, menu);
        return true;
    }

    /**
     * Build the initial UI.
     */
    public void buildUI() {

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        DrawerLayout drawerLayout = findViewById(R.id.drawer_layout);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close
        );

        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        this.leftEdit = findViewById(R.id.editTextLeft);
        this.rightEdit = findViewById(R.id.editTextRight);

        this.rightSpinner = findViewById(R.id.spinnerRight);
        this.leftSpinner = findViewById(R.id.spinnerLeft);
        this.typeSpinner = findViewById(R.id.typeSpinner);
        this.shareButton = findViewById(R.id.shareButton);

        this.typeAdapter = unitTypeSpinnerAdapterFactory.createAdapter(this);
        this.leftAdapter = spinnerAdapterFactory.createAdapter(this, WeightUnit.class);
        this.rightAdapter = spinnerAdapterFactory.createAdapter(this, WeightUnit.class);

        this.typeSpinner.setAdapter(typeAdapter);
        this.leftSpinner.setAdapter(leftAdapter);
        this.rightSpinner.setAdapter(rightAdapter);
        this.navigationView = findViewById(R.id.navigation_view);
    }

    /**
     * Set the event listeners on the UI elements.
     */
    public void setEventListeners() {
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                int id = menuItem.getItemId();
                if (id == R.id.nav_general) {
                    Intent intent = new Intent(navigationView.getContext(), MainActivity.class);
                    startActivity(intent);
                    return true;
                }
                if (id == R.id.nav_clothes) {
                    Intent intent = new Intent(navigationView.getContext(), ClothesActivity.class);
                    startActivity(intent);
                    return true;
                }
                return false;
            }
        });

        typeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                switchConversion(parent.getContext(), position);
                handleConversion(leftEdit, rightEdit, rightSpinner, leftSpinner);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        leftEdit.setOnKeyListener((View v, int keyCode, KeyEvent event) ->
                handleConversion(leftEdit, rightEdit, rightSpinner, leftSpinner));

        rightEdit.setOnKeyListener((View v, int keyCode, KeyEvent event) ->
                handleConversion(rightEdit, leftEdit, leftSpinner, rightSpinner));

        shareButton.setOnClickListener(v -> {
            this.shareUtil.share(this,
                    leftEdit.getText().toString(),
                    leftSpinner.getSelectedItem().toString(),
                    rightEdit.getText().toString(),
                    rightSpinner.getSelectedItem().toString());
        });
    }

    /**
     * Handle conversion between the edit field values.
     *
     * @param fromEdit    Edittext field to convert.
     * @param toEdit      Edittext field with conversion.
     * @param fromSpinner Spinner with unit type to convert.
     * @param toSpinner   Spinner with unit type with conversion.
     * @return            False to allow other handlers to run.
     */
    private boolean handleConversion(EditText fromEdit, EditText toEdit, Spinner fromSpinner, Spinner toSpinner) {
        String from = fromEdit.getText().toString();

        if (from.isEmpty()) {
            return false;
        }
        UnitInterface fromVal = (UnitInterface) fromSpinner.getSelectedItem();
        UnitInterface toVal = (UnitInterface) toSpinner.getSelectedItem();
        double val = Double.parseDouble(from);
        String result = this.converter.convert(toVal, fromVal, val);
        toEdit.setText(result);
        return false;
    }

    /**
     * Switch the UI to a different type of conversion.
     *
     * @param context  The application context.
     * @param position The position of the selected item in the spinner.
     */
    private void switchConversion(Context context, int position) {
        UnitType unitType = (UnitType) typeAdapter.getItem(position);
        switch (unitType) {
            case WEIGHT:
                setSpinners(context, WeightUnit.class, new WeightConverter());
                break;
            case LENGTH:
                setSpinners(context, LengthUnit.class, new LengthConverter());
                break;
            case TEMPERATURE:
                setSpinners(context, TemperatureUnit.class, new TemperatureConverter());
                break;
        }
    }

    /**
     * Populate spinners according to conversion type.
     *
     * @param context   The application context.
     * @param unitClass Enum for unit type.
     * @param converter Converter for conversion type.
     * @param <T>       Generic unit.
     */
    private <T extends Enum<T> & UnitInterface> void setSpinners(Context context, Class<T> unitClass, ConverterInterface converter) {
        ArrayAdapter<UnitInterface> leftAdapter = spinnerAdapterFactory.createAdapter(context, unitClass);
        ArrayAdapter<UnitInterface> rightAdapter = spinnerAdapterFactory.createAdapter(context, unitClass);
        leftSpinner.setAdapter(leftAdapter);
        rightSpinner.setAdapter(rightAdapter);
        setConverterType(converter);
    }

    /**
     * Set the type of converter e.g. weight, length, temperature.
     *
     * @param converter Type of converter
     */
    private void setConverterType(ConverterInterface converter) {
        this.converter = converter;
    }
}