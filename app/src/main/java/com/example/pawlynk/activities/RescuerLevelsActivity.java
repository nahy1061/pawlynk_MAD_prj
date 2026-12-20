package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;

public class RescuerLevelsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rescuer_levels);

        ImageView imgBack = findViewById(R.id.img_back);
        Button btnContinue = findViewById(R.id.btn_continue);

        imgBack.setOnClickListener(v -> finish());
        btnContinue.setOnClickListener(v -> {
            Intent intent = new Intent(this, VerifyIdActivity.class);
            intent.putExtras(getIntent());
            startActivity(intent);
        });
    }
}
