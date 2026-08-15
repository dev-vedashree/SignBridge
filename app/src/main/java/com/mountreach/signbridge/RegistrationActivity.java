package com.mountreach.signbridge;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class RegistrationActivity extends AppCompatActivity {

    EditText etRegistrationName;
    EditText etRegistrationMobileno;
    EditText etRegistrationEmail;
    EditText etRegistrationPassword;
    EditText etRegistrationConfirmPassword;

    androidx.appcompat.widget.AppCompatButton btnRegistration;

    AsyncHttpClient client;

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

        client = new AsyncHttpClient();

        // Register button
        btnRegistration.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerUser();
            }
        });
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
                etRegistrationConfirmPassword.getText().toString().trim();

        // Name validation
        if (name.isEmpty()) {
            etRegistrationName.setError("Enter your name");
            etRegistrationName.requestFocus();
            return;
        }

        // Mobile validation
        if (mobile.isEmpty()) {
            etRegistrationMobileno.setError("Enter your phone number");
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
            etRegistrationEmail.setError("Enter your email");
            etRegistrationEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etRegistrationEmail.setError("Enter a valid email");
            etRegistrationEmail.requestFocus();
            return;
        }

        // Password validation
        if (password.isEmpty()) {
            etRegistrationPassword.setError("Enter your password");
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

        // Request parameters
        RequestParams params = new RequestParams();

        params.put("name", name);
        params.put("mobile", mobile);
        params.put("email", email);
        params.put("password", password);

        // API request
        client.post(
                Urls.REGISTER_USER_API,
                params,
                new AsyncHttpResponseHandler() {

                    @Override
                    public void onStart() {
                        super.onStart();

                        btnRegistration.setEnabled(false);
                        btnRegistration.setText("Registering...");
                    }

                    @Override
                    public void onSuccess(
                            int statusCode,
                            Header[] headers,
                            byte[] responseBody) {

                        btnRegistration.setEnabled(true);
                        btnRegistration.setText("Register");

                        try {

                            String response =
                                    new String(responseBody);

                            JSONObject jsonObject =
                                    new JSONObject(response);

                            int success =
                                    jsonObject.getInt("success");

                            String message =
                                    jsonObject.getString("message");

                            if (success == 1) {

                                Toast.makeText(
                                        RegistrationActivity.this,
                                        message,
                                        Toast.LENGTH_SHORT
                                ).show();

                                // Go back to Login
                                Intent intent = new Intent(
                                        RegistrationActivity.this,
                                        LoginActivity.class
                                );

                                startActivity(intent);
                                finish();

                            } else {

                                Toast.makeText(
                                        RegistrationActivity.this,
                                        message,
                                        Toast.LENGTH_LONG
                                ).show();
                            }

                        } catch (Exception e) {

                            Toast.makeText(
                                    RegistrationActivity.this,
                                    "Invalid server response",
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            int statusCode,
                            Header[] headers,
                            byte[] responseBody,
                            Throwable error) {

                        btnRegistration.setEnabled(true);
                        btnRegistration.setText("Register");

                        Toast.makeText(
                                RegistrationActivity.this,
                                "Unable to connect to server",
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }
}