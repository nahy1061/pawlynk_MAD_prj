package com.example.pawlynk;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pawlynk.activities.LoginActivity;

public class MainActivity extends AppCompatActivity {

    private static final long SPLASH_DELAY_MS = 3000L;
    private final Handler splashHandler = new Handler(Looper.getMainLooper());
    private final Runnable goToLogin = () -> {
        startActivity(new Intent(MainActivity.this, LoginActivity.class));
        finish();
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        splashHandler.postDelayed(goToLogin, SPLASH_DELAY_MS);
    }

    @Override
    protected void onDestroy() {
        splashHandler.removeCallbacks(goToLogin);
        super.onDestroy();
    }
}
