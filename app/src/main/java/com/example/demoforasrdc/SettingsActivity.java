package com.example.demoforasrdc;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.materialswitch.MaterialSwitch;

public class SettingsActivity extends AppCompatActivity {

    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_settings);

        // Initialize local settings storage
        preferences = getSharedPreferences(
                "ASRDC_Settings", MODE_PRIVATE
        );

        // Back button
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Connect all switches
        setupSwitch(R.id.switchSearchOffline, "searchOffline", false);
        setupSwitch(R.id.switchTwoColumns, "twoColumns", true);
        setupSwitch(R.id.switchHyphenated, "hyphenated", true);
        setupSwitch(R.id.switchKeepFilter, "keepFilter", false);
        setupSwitch(R.id.switchScrollTop, "scrollTop", true);
        setupSwitch(R.id.switchGroupedDetails, "groupedDetails", true);
        setupSwitch(R.id.switchDetailsNotifications, "detailsNotifications", true);

        // Logout button
        Button btnLogout = findViewById(R.id.btnLogout);
        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> {
                DatabaseHelper db = new DatabaseHelper(SettingsActivity.this);
                db.logout();

                Intent intent = new Intent(SettingsActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            });
        }
    }

    // Load saved value and save changes
    private void setupSwitch(int viewId, String key, boolean defaultValue) {

        MaterialSwitch settingSwitch = findViewById(viewId);

        if (settingSwitch != null) {
            // Restore previously saved setting
            settingSwitch.setChecked(
                    preferences.getBoolean(key, defaultValue)
            );

            // Save whenever the user changes the switch
            settingSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {

                preferences.edit()
                        .putBoolean(key, isChecked)
                        .apply();

            });
        }
    }
}