package com.mountreach.signbridge;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrationActivity extends AppCompatActivity {

    EditText etRegistrationName;
    EditText etRegistrationMobileno;
    EditText etRegistrationEmail;
    EditText etRegistrationPassword;
    EditText etRegistrationConfirmPassword;

    androidx.appcompat.widget.AppCompatButton btnRegistration;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_registration);

        // Initialize views
        etRegistrationName =
                findViewById(R.id.etRegistrationName);

        etRegistrationMobileno =
                findViewById(R.id.etRegistrationMobileno);

        etRegistrationEmail =
                findViewById(R.id.etRegistrationEmail);

        etRegistrationPassword =
                findViewById(R.id.etRegistrationPassword);

        etRegistrationConfirmPassword =
                findViewById(R.id.etRegistrationConfirmPassword);

        btnRegistration =
                findViewById(R.id.btnRegistration);

        // SharedPreferences
        preferences = getSharedPreferences(
                "SignBridgePrefs",
                MODE_PRIVATE
        );

        // Register button
        btnRegistration.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        registerUser();
                    }
                }
        );
    }

    private void registerUser() {

        String name =
                etRegistrationName.getText().toString().trim();

        String mobile =
                etRegistrationMobileno.getText().toString().trim();

        String email =
                etRegistrationEmail.getText().toString().trim();

        String password =
                etRegistrationPassword.getText().toString().trim();

        String confirmPassword =
                etRegistrationConfirmPassword
                        .getText().toString().trim();

        // Name validation
        if (name.isEmpty()) {

            etRegistrationName.setError("Enter your name");
            etRegistrationName.requestFocus();
            return;
        }

        // Mobile validation
        if (mobile.isEmpty()) {

            etRegistrationMobileno.setError(
                    "Enter your phone number"
            );

            etRegistrationMobileno.requestFocus();
            return;
        }

        if (mobile.length() != 10) {

            etRegistrationMobileno.setError(
                    "Enter a valid 10-digit phone number"
            );

            etRegistrationMobileno.requestFocus();
            return;
        }

        // Email validation
        if (email.isEmpty()) {

            etRegistrationEmail.setError(
                    "Enter your email"
            );

            etRegistrationEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS
                .matcher(email)
                .matches()) {

            etRegistrationEmail.setError(
                    "Enter a valid email"
            );

            etRegistrationEmail.requestFocus();
            return;
        }

        // Password validation
        if (password.isEmpty()) {

            etRegistrationPassword.setError(
                    "Enter your password"
            );

            etRegistrationPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {

            etRegistrationPassword.setError(
                    "Password must be at least 6 characters"
            );

            etRegistrationPassword.requestFocus();
            return;
        }

        // Confirm password
        if (confirmPassword.isEmpty()) {

            etRegistrationConfirmPassword.setError(
                    "Confirm your password"
            );

            etRegistrationConfirmPassword.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {

            etRegistrationConfirmPassword.setError(
                    "Passwords do not match"
            );

            etRegistrationConfirmPassword.requestFocus();
            return;
        }

        // Save user data in SharedPreferences
        preferences.edit()
                .putString("name", name)
                .putString("mobile", mobile)
                .putString("email", email)
                .putString("password", password)
                .putBoolean("registered", true)
                .apply();

        Toast.makeText(
                RegistrationActivity.this,
                "Registration successful",
                Toast.LENGTH_SHORT
        ).show();

        // Go to Login
        Intent intent = new Intent(
                RegistrationActivity.this,
                LoginActivity.class
        );

        startActivity(intent);
        finish();
    }
}