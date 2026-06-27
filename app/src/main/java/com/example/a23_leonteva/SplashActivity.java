package com.example.a23_leonteva;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_TIMEOUT = 4000;
    private Handler handler = new Handler(Looper.getMainLooper());
    private Runnable runnable = () -> {
        startActivity(new Intent(SplashActivity.this, OnboardingActivity.class));
        finish();
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        handler.postDelayed(runnable, SPLASH_TIMEOUT);

        findViewById(android.R.id.content).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handler.removeCallbacks(runnable); // убираем таймер, чтобы не открылось дважды
                startActivity(new Intent(SplashActivity.this, OnboardingActivity.class));
                finish();
            }
        });
    }
}