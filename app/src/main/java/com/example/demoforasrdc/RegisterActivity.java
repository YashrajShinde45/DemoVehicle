package com.example.demoforasrdc;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText etMobile;
    TextView tvMobileCounter;
    Spinner spinnerRole;

    Button btnRegister, btnSignIn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Connect XML views
        etMobile = findViewById(R.id.etMobile);
        tvMobileCounter = findViewById(R.id.tvMobileCounter);
        spinnerRole = findViewById(R.id.spinnerRole);
        btnRegister = findViewById(R.id.btnRegister);
        btnSignIn = findViewById(R.id.btnSignIn);

        // Team role dropdown options
        String[] roles = {
                "Field Recovery Agent",
                "Office Dispatch Staff",
                "Zone Supervisor"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                roles
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerRole.setAdapter(adapter);

        // Mobile number counter
        etMobile.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {

                tvMobileCounter.setText(s.length() + "/10");
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Register button
        btnRegister.setOnClickListener(v -> {
            String mobile = etMobile.getText().toString().trim();
            if (mobile.isEmpty()) {
                etMobile.setError("Enter mobile number");
            } else if (mobile.length() != 10) {
                etMobile.setError("Enter valid 10 digit number");
            } else {
                Toast.makeText(
                        this,
                        "Registration successful",
                        Toast.LENGTH_SHORT
                ).show();

                Intent intent = new Intent(RegisterActivity.this, DashboardActivity.class);
                startActivity(intent);
                finish();
            }
        });

        // Sign in button
        btnSignIn.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}