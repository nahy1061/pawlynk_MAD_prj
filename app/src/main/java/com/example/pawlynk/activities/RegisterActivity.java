package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatCheckBox;

import com.example.pawlynk.R;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText editName = findViewById(R.id.edit_name);
        EditText editEmail = findViewById(R.id.edit_email);
        EditText editCity = findViewById(R.id.edit_city);
        EditText editPassword = findViewById(R.id.edit_password);
        EditText editConfirm = findViewById(R.id.edit_confirm_password);
        AppCompatCheckBox checkAge = findViewById(R.id.check_age_confirm);
        Button btnRegister = findViewById(R.id.btn_register);
        TextView tvLogin = findViewById(R.id.tv_login);

        String role = getIntent().getStringExtra("role");
        boolean isRescuer = "Rescuer".equals(role);
        if (isRescuer) {
            checkAge.setVisibility(View.VISIBLE);
        }

        tvLogin.setOnClickListener(v -> finish());

        btnRegister.setOnClickListener(v -> {
            String name = editName.getText().toString().trim();
            String email = editEmail.getText().toString().trim();
            String city = editCity.getText().toString().trim();
            String password = editPassword.getText().toString().trim();
            String confirm = editConfirm.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || city.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(this, R.string.fields_empty, Toast.LENGTH_SHORT).show();
                return;
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, R.string.email_invalid, Toast.LENGTH_SHORT).show();
                return;
            }
            if (!isValidPassword(password)) {
                return;
            }
            if (!password.equals(confirm)) {
                Toast.makeText(this, R.string.passwords_mismatch, Toast.LENGTH_SHORT).show();
                return;
            }
            if (isRescuer && !checkAge.isChecked()) {
                Toast.makeText(this, R.string.age_checkbox_required, Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, R.string.registration_complete, Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(RegisterActivity.this, HomeActivity.class);
            intent.putExtra("email", email);
            intent.putExtra("role", isRescuer ? "Rescuer" : "Reporter");
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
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
