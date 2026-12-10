package com.example.demoforasrdc;

import android.os.Bundle;
import android.text.InputFilter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private EditText etPlateDigits, etPlateSeries;
    private ImageButton btnSearchVehicle, btnSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        etPlateDigits = findViewById(R.id.etPlateDigits);
        etPlateSeries = findViewById(R.id.etPlateSeries);

        // Ensure series input automatically converts to uppercase and limits to 4 chars
        if (etPlateSeries != null) {
            etPlateSeries.setFilters(new InputFilter[]{
                    new InputFilter.AllCaps(),
                    new InputFilter.LengthFilter(4)
            });
        }

        btnSearchVehicle = findViewById(R.id.btnSearchVehicle);
        btnSettings = findViewById(R.id.btnSettings);

        // Vehicle search button
        if (btnSearchVehicle != null) {
            btnSearchVehicle.setOnClickListener(v -> {

                String digits = etPlateDigits.getText().toString().trim();
                String series = etPlateSeries.getText().toString().trim().toUpperCase();

                if (digits.length() != 4) {
                    etPlateDigits.setError("Enter last 4 digits");
                    return;
                }

                if (series.isEmpty()) {
                    etPlateSeries.setError("Enter series letters");
                    return;
                }

                Toast.makeText(
                        this,
                        "Searching vehicle: " + digits + " " + series,
                        Toast.LENGTH_SHORT
                ).show();
            });
        }

        // Settings button
        if (btnSettings != null) {
            btnSettings.setOnClickListener(v -> {
                Toast.makeText(
                        this,
                        "Settings clicked",
                        Toast.LENGTH_SHORT
                ).show();
            });
        }
    }
}
