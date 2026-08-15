package com.mountreach.signbridge;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.signbridge.LoginActivity;
import com.example.signbridge.Urls;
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

    androidx.appcompat.widget.AppCompatButton btnRegistrationRegister;

    AsyncHttpClient client;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_registration);

        // Initialization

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

       // btnRegistrationRegister =
               // findViewById(R.id.btnRegistrationRegister);

        client = new AsyncHttpClient();


        // Register Button

        btnRegistrationRegister.setOnClickListener(
                new View.OnClickListener() {

                    @Override
                    public void onClick(View v) {

                        registerUser();
                    }
                }
        );
    }


    // Registration Method

    private void registerUser() {

        String name =
                etRegistrationName.getText().toString().trim();

        String mobileno =
                etRegistrationMobileno.getText().toString().trim();

        String email =
                etRegistrationEmail.getText().toString().trim();

        String password =
                etRegistrationPassword.getText().toString().trim();

        String confirmPassword =
                etRegistrationConfirmPassword
                        .getText()
                        .toString()
                        .trim();


        // ---------------- VALIDATION ----------------

        if (name.isEmpty()) {

            etRegistrationName.setError(
                    "Enter your full name"
            );

            etRegistrationName.requestFocus();
            return;
        }


        if (mobileno.isEmpty()) {

            etRegistrationMobileno.setError(
                    "Enter phone number"
            );

            etRegistrationMobileno.requestFocus();
            return;
        }


        if (mobileno.length() != 10) {

            etRegistrationMobileno.setError(
                    "Enter a valid 10 digit phone number"
            );

            etRegistrationMobileno.requestFocus();
            return;
        }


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


        if (password.isEmpty()) {

            etRegistrationPassword.setError(
                    "Enter password"
            );

            etRegistrationPassword.requestFocus();
            return;
        }


        if (password.length() < 6) {

            etRegistrationPassword.setError(
                    "Password must contain at least 6 characters"
            );

            etRegistrationPassword.requestFocus();
            return;
        }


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


        // ---------------- REQUEST PARAMETERS ----------------

        RequestParams params = new RequestParams();

        params.put("name", name);
        params.put("mobileno", mobileno);
        params.put("email", email);
        params.put("password", password);


        // ---------------- API REQUEST ----------------

        client.post(
                Urls.REGISTER_USER_API,
                params,
                new AsyncHttpResponseHandler() {

                    @Override
                    public void onStart() {

                        super.onStart();

                        btnRegistrationRegister
                                .setEnabled(false);

                        btnRegistrationRegister
                                .setText("Registering...");
                    }


                    @Override
                    public void onSuccess(
                            int statusCode,
                            Header[] headers,
                            byte[] responseBody) {

                        btnRegistrationRegister
                                .setEnabled(true);

                        btnRegistrationRegister
                                .setText("Register");


                        try {

                            String response =
                                    new String(responseBody);

                            JSONObject jsonObject =
                                    new JSONObject(response);


                            int success =
                                    jsonObject
                                            .getInt("success");


                            String message =
                                    jsonObject
                                            .getString("message");


                            if (success == 1) {

                                Toast.makeText(
                                        RegistrationActivity.this,
                                        message,
                                        Toast.LENGTH_LONG
                                ).show();


                                // Go to Login

                                Intent intent =
                                        new Intent(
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

                        btnRegistrationRegister
                                .setEnabled(true);

                        btnRegistrationRegister
                                .setText("Register");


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