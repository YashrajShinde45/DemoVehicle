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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Connect XML views
        etMobileNumber = findViewById(R.id.etMobileNumber);
        tvMobileCounter = findViewById(R.id.tvMobileCounter);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        tvMoveAccount = findViewById(R.id.tvMoveAccount);

        // Update mobile number counter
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

        // Login button
        btnLogin.setOnClickListener(v -> {

            String mobile = etMobileNumber.getText().toString().trim();

            if (mobile.isEmpty()) {
                etMobileNumber.setError("Enter mobile number");
            } else if (mobile.length() != 10) {
                etMobileNumber.setError("Enter valid 10 digit number");
            } else {
                Toast.makeText(
                        this,
                        "Mobile number entered successfully",
                        Toast.LENGTH_SHORT
                ).show();

                Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                startActivity(intent);
                finish();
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