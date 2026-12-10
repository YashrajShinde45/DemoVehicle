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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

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

        // Register button with input validation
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

            Toast.makeText(
                    this,
                    "Registration successful",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(RegisterActivity.this, DashboardActivity.class);
            startActivity(intent);
            finish();
        });

        // Sign in button
        btnSignIn.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}