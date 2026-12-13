package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;

public class ForgotPasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        EditText editEmail = findViewById(R.id.edit_email);
        Button btnSendReset = findViewById(R.id.btn_send_reset);

        btnSendReset.setOnClickListener(v -> {
            String email = editEmail.getText().toString().trim();

            if (email.isEmpty()) {
                Toast.makeText(this, R.string.fields_empty, Toast.LENGTH_SHORT).show();
                return;
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, R.string.email_invalid, Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, R.string.reset_done, Toast.LENGTH_LONG).show();
            startActivity(new Intent(ForgotPasswordActivity.this, NewPasswordActivity.class));
        });
    }
}
