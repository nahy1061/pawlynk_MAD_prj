package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;

public class ReportConfirmationActivity extends AppCompatActivity {

    private String email;
    private String role;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_confirmation);

        email = getIntent().getStringExtra("email");
        role = getIntent().getStringExtra("role");

        findViewById(R.id.btn_view_my_report).setOnClickListener(v -> goHome("reports"));
        findViewById(R.id.btn_back_to_home).setOnClickListener(v -> goHome("home"));
    }

    @Override
    public void onBackPressed() {
        goHome("home");
    }

    private void goHome(String openTab) {
        Intent intent = new Intent(this, HomeActivity.class);
        intent.putExtra("email", email);
        intent.putExtra("role", role);
        intent.putExtra("openTab", openTab);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
