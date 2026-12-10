package com.example.demoforasrdc;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etMobileNumber;
    TextView tvMobileCounter;
    Button btnLogin;
    Button btnRegister;
    TextView tvMoveAccount;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        db = new DatabaseHelper(this);

        // Connect XML views
        etMobileNumber = findViewById(R.id.etMobileNumber);
        tvMobileCounter = findViewById(R.id.tvMobileCounter);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        tvMoveAccount = findViewById(R.id.tvMoveAccount);

        // Update mobile number counter
        if (etMobileNumber != null && tvMobileCounter != null) {
            etMobileNumber.addTextChangedListener(new TextWatcher() {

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

        // Login button with SQLite verification
        btnLogin.setOnClickListener(v -> {

            String mobile = etMobileNumber != null ? etMobileNumber.getText().toString().trim() : "";

            if (mobile.isEmpty()) {
                if (etMobileNumber != null) etMobileNumber.setError("Enter mobile number");
            } else if (mobile.length() != 10) {
                if (etMobileNumber != null) etMobileNumber.setError("Enter valid 10 digit number");
            } else if (db.checkMobile(mobile)) {
                // Number exists in SQLite database -> log in user
                int userId = db.getUserId(mobile);
                db.saveSession(userId);

                Toast.makeText(
                        this,
                        "Login successful!",
                        Toast.LENGTH_SHORT
                ).show();

                Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                startActivity(intent);
                finish();
            } else {
                // Number is not registered
                if (etMobileNumber != null) {
                    etMobileNumber.setError("Mobile number not registered. Please register first.");
                }
                Toast.makeText(
                        this,
                        "Mobile number not registered. Please register first.",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // Register button
        btnRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

        // Move account button
        tvMoveAccount.setOnClickListener(v -> {
            Toast.makeText(this, "Move account screen coming soon",
                    Toast.LENGTH_SHORT).show();
        });
    }
}