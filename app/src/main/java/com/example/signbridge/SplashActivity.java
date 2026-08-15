package com.example.signbridge;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

import com.mountreach.signbridge.R;

public class SplashActivity extends AppCompatActivity {


    ImageView imgLogo;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_splash);


        imgLogo = findViewById(R.id.imgLogo);
        progressBar = findViewById(R.id.progressBar);


        Animation fade = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        imgLogo.startAnimation(fade);

        Handler h1 = new Handler();

        h1.postDelayed(new Runnable() {

            @Override
            public void run() {

                Intent i = new Intent(SplashActivity.this, LoginActivity.class);

                startActivity(i);
                finish();
            }

        }, 3000);
    }
}