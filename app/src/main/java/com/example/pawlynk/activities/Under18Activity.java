package com.example.pawlynk.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;

public class Under18Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_under18);

        Button btnContinueReporter = findViewById(R.id.btn_continue_reporter);
        TextView tvGoBack = findViewById(R.id.tv_go_back);

        btnContinueReporter.setOnClickListener(v -> {
            setResult(RESULT_OK);
            finish();
        });
        tvGoBack.setOnClickListener(v -> finish());
    }
}
