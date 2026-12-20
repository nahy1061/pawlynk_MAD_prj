package com.example.pawlynk.activities;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;

/** Built per the Claude mockups (screen 7) but NOT wired into the sign-up flow yet —
 *  will be used once real email verification is implemented. */
public class VerifyEmailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verify_email);

        Button btnOpenEmail = findViewById(R.id.btn_open_email);
        TextView tvResend = findViewById(R.id.tv_resend);

        btnOpenEmail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_MAIN);
            intent.addCategory(Intent.CATEGORY_APP_EMAIL);
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, R.string.no_email_app, Toast.LENGTH_SHORT).show();
            }
        });
        tvResend.setOnClickListener(v ->
                Toast.makeText(this, R.string.resend_demo, Toast.LENGTH_SHORT).show());
    }
}
