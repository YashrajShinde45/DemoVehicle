package com.example.demoforasrdc;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText etFullName;
    EditText etMobile;
    EditText etEmail;
    TextView tvMobileCounter;

    Button btnRegister, btnSignIn;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = new DatabaseHelper(this);

        // Connect XML views
        etFullName = findViewById(R.id.etFullName);
        etMobile = findViewById(R.id.etMobile);
        etEmail = findViewById(R.id.etEmail);
        tvMobileCounter = findViewById(R.id.tvMobileCounter);
        btnRegister = findViewById(R.id.btnRegister);
        btnSignIn = findViewById(R.id.btnSignIn);

        // Mobile number counter
        if (etMobile != null && tvMobileCounter != null) {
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
        }

        // Register button with input validation and SQLite check
        btnRegister.setOnClickListener(v -> {
            String fullName = etFullName != null ? etFullName.getText().toString().trim() : "";
            String mobile = etMobile != null ? etMobile.getText().toString().trim() : "";
            String email = etEmail != null ? etEmail.getText().toString().trim() : "";

            if (fullName.isEmpty()) {
                if (etFullName != null) etFullName.setError("Enter full name");
                return;
            }

            if (mobile.isEmpty()) {
                if (etMobile != null) etMobile.setError("Enter mobile number");
                return;
            }

            if (mobile.length() != 10) {
                if (etMobile != null) etMobile.setError("Enter valid 10 digit number");
                return;
            }

            if (email.isEmpty()) {
                if (etEmail != null) etEmail.setError("Enter email address");
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                if (etEmail != null) etEmail.setError("Enter valid email address");
                return;
            }

            // Check if mobile number is already registered in SQLite
            if (db.checkMobile(mobile)) {
                if (etMobile != null) etMobile.setError("Mobile number already registered");
                Toast.makeText(this, "Mobile number already registered. Please log in.", Toast.LENGTH_SHORT).show();
                return;
            }

            // Register user in SQLite database
            long userId = db.registerUser(fullName, mobile);
            if (userId != -1) {
                Toast.makeText(this, "Registration successful! Please log in.", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Registration failed. Please try again.", Toast.LENGTH_SHORT).show();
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