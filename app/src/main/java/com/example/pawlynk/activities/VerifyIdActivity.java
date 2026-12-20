package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;

public class VerifyIdActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verify_id);

        ImageView imgBack = findViewById(R.id.img_back);
        Button btnUploadContinue = findViewById(R.id.btn_upload_continue);
        TextView tvSkip = findViewById(R.id.tv_skip);

        imgBack.setOnClickListener(v -> finish());

        btnUploadContinue.setOnClickListener(v -> {
            Toast.makeText(this, R.string.id_uploaded_demo, Toast.LENGTH_SHORT).show();
            goHome();
        });
        tvSkip.setOnClickListener(v -> goHome());
    }

    private void goHome() {
        Intent intent = new Intent(this, HomeActivity.class);
        intent.putExtras(getIntent());
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}
