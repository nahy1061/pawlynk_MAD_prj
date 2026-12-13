package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;

public class NewPasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_password);

        EditText editNewPassword = findViewById(R.id.edit_new_password);
        EditText editConfirm = findViewById(R.id.edit_confirm_new_password);
        Button btnReset = findViewById(R.id.btn_reset);

        btnReset.setOnClickListener(v -> {
            String password = editNewPassword.getText().toString().trim();
            String confirm = editConfirm.getText().toString().trim();

            if (password.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(this, R.string.fields_empty, Toast.LENGTH_SHORT).show();
                return;
            }
            if (!isValidPassword(password)) {
                return;
            }
            if (!password.equals(confirm)) {
                Toast.makeText(this, R.string.passwords_mismatch, Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, R.string.password_updated, Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(NewPasswordActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }

    private boolean isValidPassword(String password) {
        if (password.length() < 8) {
            Toast.makeText(this, R.string.password_too_short, Toast.LENGTH_SHORT).show();
            return false;
        }
        if (!password.matches(".*[a-zA-Z].*")) {
            Toast.makeText(this, R.string.password_needs_letter, Toast.LENGTH_SHORT).show();
            return false;
        }
        if (!password.matches(".*[0-9].*")) {
            Toast.makeText(this, R.string.password_needs_number, Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
}
