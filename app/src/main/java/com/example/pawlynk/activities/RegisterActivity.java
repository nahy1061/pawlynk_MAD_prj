package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;
import com.example.pawlynk.auth.GoogleSignInHelper;
import com.google.android.material.datepicker.MaterialDatePicker;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

public class RegisterActivity extends AppCompatActivity {

    private static final int AGE_RESUCER_MIN = 18;

    private String role = "Reporter";
    private long dobMillis = -1L;

    private EditText editName;
    private EditText editEmail;
    private EditText editDob;
    private EditText editPassword;
    private EditText editConfirm;
    private TextView tvRoleSubtitle;
    private TextView tvDobHelper;

    private final ActivityResultLauncher<Intent> under18Launcher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK) {
                    role = "Reporter";
                    applyRoleUi();
                    Toast.makeText(this, R.string.switched_to_reporter, Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        editName = findViewById(R.id.edit_name);
        editEmail = findViewById(R.id.edit_email);
        editDob = findViewById(R.id.edit_dob);
        editPassword = findViewById(R.id.edit_password);
        editConfirm = findViewById(R.id.edit_confirm_password);
        tvRoleSubtitle = findViewById(R.id.tv_role_subtitle);
        tvDobHelper = findViewById(R.id.tv_dob_helper);
        Button btnRegister = findViewById(R.id.btn_register);
        Button btnGoogle = findViewById(R.id.btn_google);
        TextView tvLogin = findViewById(R.id.tv_login);

        String intentRole = getIntent().getStringExtra("role");
        if ("Rescuer".equals(intentRole)) {
            role = "Rescuer";
        }
        applyRoleUi();

        editDob.setOnClickListener(v -> showDatePicker());
        tvLogin.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
        btnGoogle.setOnClickListener(v -> GoogleSignInHelper.signIn(this));

        btnRegister.setOnClickListener(v -> {
            String name = editName.getText().toString().trim();
            String email = editEmail.getText().toString().trim();
            String password = editPassword.getText().toString().trim();
            String confirm = editConfirm.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || dobMillis < 0 || password.isEmpty() || confirm.isEmpty()) {
                if (dobMillis < 0 && !name.isEmpty() && !email.isEmpty()) {
                    Toast.makeText(this, R.string.dob_required, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, R.string.fields_empty, Toast.LENGTH_SHORT).show();
                }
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
            if ("Rescuer".equals(role) && calculateAge(dobMillis) < AGE_RESUCER_MIN) {
                under18Launcher.launch(new Intent(RegisterActivity.this, Under18Activity.class));
                return;
            }

            Intent intent = new Intent(RegisterActivity.this, SetLocationActivity.class);
            intent.putExtra("name", name);
            intent.putExtra("email", email);
            intent.putExtra("role", role);
            intent.putExtra("dob", editDob.getText().toString().trim());
            intent.putExtra("dob_millis", dobMillis);
            startActivity(intent);
        });
    }

    private void showDatePicker() {
        MaterialDatePicker<Long> picker = MaterialDatePicker.Builder.datePicker()
                .setTitleText(R.string.date_of_birth)
                .setSelection(dobMillis >= 0 ? dobMillis : MaterialDatePicker.todayInUtcMilliseconds())
                .build();
        picker.addOnPositiveButtonClickListener(selection -> {
            dobMillis = selection;
            SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
            format.setTimeZone(TimeZone.getTimeZone("UTC"));
            editDob.setText(format.format(selection));
        });
        picker.show(getSupportFragmentManager(), "dob_picker");
    }

    private void applyRoleUi() {
        tvRoleSubtitle.setText(getString(R.string.signing_up_as, role));
        tvDobHelper.setVisibility("Rescuer".equals(role) ? android.view.View.VISIBLE : android.view.View.GONE);
    }

    private int calculateAge(long millis) {
        Calendar dob = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        dob.setTimeInMillis(millis);
        Calendar today = Calendar.getInstance();
        int age = today.get(Calendar.YEAR) - dob.get(Calendar.YEAR);
        if (today.get(Calendar.MONTH) < dob.get(Calendar.MONTH)
                || (today.get(Calendar.MONTH) == dob.get(Calendar.MONTH)
                && today.get(Calendar.DAY_OF_MONTH) < dob.get(Calendar.DAY_OF_MONTH))) {
            age--;
        }
        return age;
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
