package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;

public class RoleSelectionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        LinearLayout cardReporter = findViewById(R.id.card_reporter);
        LinearLayout cardRescuer = findViewById(R.id.card_rescuer);

        cardReporter.setOnClickListener(v -> openRegister("Reporter"));
        cardRescuer.setOnClickListener(v -> openRegister("Rescuer"));
    }

    private void openRegister(String role) {
        Intent intent = new Intent(RoleSelectionActivity.this, RegisterActivity.class);
        intent.putExtra("role", role);
        startActivity(intent);
    }
}
