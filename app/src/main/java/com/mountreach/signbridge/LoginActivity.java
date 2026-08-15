package com.mountreach.signbridge;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputType;
import android.util.Patterns;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etLoginEmail, etLoginPassword;
    TextView tvLoginForgetPassword, tvLogin;
    CheckBox cbLoginShowHidePassword;
    androidx.appcompat.widget.AppCompatButton btnLoginLogin;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);

        // Initialize views
        etLoginEmail = findViewById(R.id.etLoginEmail);
        etLoginPassword = findViewById(R.id.etLoginPassword);
        tvLoginForgetPassword = findViewById(R.id.tvLoginForgetPassword);
        tvLogin = findViewById(R.id.tvLogin);
        cbLoginShowHidePassword = findViewById(R.id.cbLoginShowHidePassword);
        btnLoginLogin = findViewById(R.id.btnLoginLogin);

        // SharedPreferences
        preferences = getSharedPreferences(
                "SignBridgePrefs",
                MODE_PRIVATE
        );

        // Login button
        btnLoginLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginUser();
            }
        });

        // Show / Hide Password
        cbLoginShowHidePassword.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    if (isChecked) {

                        etLoginPassword.setInputType(
                                InputType.TYPE_CLASS_TEXT |
                                        InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                        );

                    } else {

                        etLoginPassword.setInputType(
                                InputType.TYPE_CLASS_TEXT |
                                        InputType.TYPE_TEXT_VARIATION_PASSWORD
                        );
                    }

                    etLoginPassword.setSelection(
                            etLoginPassword.length()
                    );
                }
        );

        // Register
        tvLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        LoginActivity.this,
                        RegistrationActivity.class
                );

                startActivity(intent);
            }
        });

        // Forgot Password
        tvLoginForgetPassword.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Toast.makeText(
                                LoginActivity.this,
                                "Forgot Password feature coming soon",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
        );
    }

    private void loginUser() {

        String email =
                etLoginEmail.getText().toString().trim();

        String password =
                etLoginPassword.getText().toString().trim();

        // Email validation
        if (email.isEmpty()) {
            etLoginEmail.setError("Enter your email");
            etLoginEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etLoginEmail.setError("Enter a valid email");
            etLoginEmail.requestFocus();
            return;
        }

        // Password validation
        if (password.isEmpty()) {
            etLoginPassword.setError("Enter your password");
            etLoginPassword.requestFocus();
            return;
        }

        // Get saved data
        String savedEmail =
                preferences.getString("email", "");

        String savedPassword =
                preferences.getString("password", "");

        // Check login
        if (email.equals(savedEmail)
                && password.equals(savedPassword)) {

            Toast.makeText(
                    LoginActivity.this,
                    "Login successful",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    LoginActivity.this,
                    HomeActivity.class
            );

            startActivity(intent);
            finish();

        } else {

            Toast.makeText(
                    LoginActivity.this,
                    "Invalid email or password",
                    Toast.LENGTH_LONG
            ).show();
        }
    }
}