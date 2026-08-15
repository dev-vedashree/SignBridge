package com.example.signbridge;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.util.Patterns;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Button;
import android.widget.CompoundButton;
import androidx.appcompat.app.AppCompatActivity;

import com.loopj.android.http.AsyncHttpClient;
import cz.msebera.android.httpclient.Header;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestHandle;
import com.loopj.android.http.RequestParams;
import com.mountreach.signbridge.R;

import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class LoginActivity extends AppCompatActivity {

    EditText etLoginEmail, etLoginPassword;
    TextView tvLoginForgetPassword, tvLogin;
    CheckBox cbLoginShowHidePassword;
    androidx.appcompat.widget.AppCompatButton btnLoginLogin;

    AsyncHttpClient client;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);

        // Initialization

        etLoginEmail = findViewById(R.id.etLoginEmail);
        etLoginPassword = findViewById(R.id.etLoginPassword);

        tvLoginForgetPassword =
                findViewById(R.id.tvLoginForgetPassword);

        tvLogin =
                findViewById(R.id.tvLogin);

        cbLoginShowHidePassword =
                findViewById(R.id.cbLoginShowHidePassword);

        btnLoginLogin =
                findViewById(R.id.btnLoginLogin);

        client = new AsyncHttpClient();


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


    // Login Method

    private void loginUser() {

        String email =
                etLoginEmail.getText().toString().trim();

        String password =
                etLoginPassword.getText().toString().trim();


        // Validation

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


        if (password.isEmpty()) {

            etLoginPassword.setError("Enter your password");
            etLoginPassword.requestFocus();
            return;
        }


        // Request parameters

        RequestParams params = new RequestParams();

        params.put("email", email);
        params.put("password", password);


        // API Request

        RequestHandle post = client.post(
                Urls.LOGIN_USER_API,
                params,
                new AsyncHttpResponseHandler() {

                    @Override
                    public void onStart() {
                        super.onStart();

                        btnLoginLogin.setEnabled(false);
                        btnLoginLogin.setText("Logging in...");
                    }


                    @Override
                    public void onSuccess(
                            int statusCode,
                            Header[] headers,
                            byte[] responseBody) {

                        btnLoginLogin.setEnabled(true);
                        btnLoginLogin.setText("Login");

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
                                        LoginActivity.this,
                                        message,
                                        Toast.LENGTH_SHORT
                                ).show();


                                // Open MainActivity

                                Intent intent = new Intent(
                                        LoginActivity.this,
                                        MainActivity.class
                                );

                                startActivity(intent);

                                // Don't return to Login
                                finish();

                            } else {

                                Toast.makeText(
                                        LoginActivity.this,
                                        message,
                                        Toast.LENGTH_LONG
                                ).show();
                            }


                        } catch (Exception e) {

                            Toast.makeText(
                                    LoginActivity.this,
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

                        btnLoginLogin.setEnabled(true);
                        btnLoginLogin.setText("Login");

                        Toast.makeText(
                                LoginActivity.this,
                                "Unable to connect to server",
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }
}