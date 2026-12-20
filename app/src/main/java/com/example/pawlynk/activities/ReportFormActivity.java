package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;
import com.example.pawlynk.data.InMemoryCaseStore;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;

public class ReportFormActivity extends AppCompatActivity {

    private String email;
    private String role;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_form);

        email = getIntent().getStringExtra("email");
        role = getIntent().getStringExtra("role");

        RadioGroup speciesGroup = findViewById(R.id.species_group);
        RadioGroup urgencyGroup = findViewById(R.id.urgency_group);
        TextInputLayout tilSpeciesOther = findViewById(R.id.til_species_other);
        TextInputEditText editSpeciesOther = findViewById(R.id.edit_species_other);
        TextInputEditText editDescription = findViewById(R.id.edit_description);
        Button btnSubmit = findViewById(R.id.btn_submit_report);

        CheckBox checkStray = findViewById(R.id.check_tag_stray);
        CheckBox checkAbandoned = findViewById(R.id.check_tag_abandoned);
        CheckBox checkInjured = findViewById(R.id.check_tag_injured);
        CheckBox checkAbused = findViewById(R.id.check_tag_abused);
        CheckBox checkMalnourished = findViewById(R.id.check_tag_malnourished);
        CheckBox checkSick = findViewById(R.id.check_tag_sick);
        CheckBox checkOther = findViewById(R.id.check_tag_other);

        speciesGroup.setOnCheckedChangeListener((group, checkedId) ->
                tilSpeciesOther.setVisibility(checkedId == R.id.radio_other
                        ? View.VISIBLE : View.GONE));

        btnSubmit.setOnClickListener(v -> {
            int speciesId = speciesGroup.getCheckedRadioButtonId();
            if (speciesId == -1) {
                Toast.makeText(this, R.string.species_required, Toast.LENGTH_SHORT).show();
                return;
            }
            String species;
            if (speciesId == R.id.radio_dog) {
                species = getString(R.string.species_dog);
            } else if (speciesId == R.id.radio_cat) {
                species = getString(R.string.species_cat);
            } else {
                species = getString(R.string.species_other);
            }
            String speciesOther = editSpeciesOther.getText().toString().trim();
            if (getString(R.string.species_other).equals(species) && speciesOther.isEmpty()) {
                Toast.makeText(this, R.string.species_other_required, Toast.LENGTH_SHORT).show();
                return;
            }

            List<String> tags = new ArrayList<>();
            if (checkStray.isChecked()) tags.add(getString(R.string.tag_stray));
            if (checkAbandoned.isChecked()) tags.add(getString(R.string.tag_abandoned));
            if (checkInjured.isChecked()) tags.add(getString(R.string.tag_injured));
            if (checkAbused.isChecked()) tags.add(getString(R.string.tag_abused));
            if (checkMalnourished.isChecked()) tags.add(getString(R.string.tag_malnourished));
            if (checkSick.isChecked()) tags.add(getString(R.string.tag_sick));
            if (checkOther.isChecked()) tags.add(getString(R.string.tag_other));
            if (tags.isEmpty()) {
                Toast.makeText(this, R.string.condition_required, Toast.LENGTH_SHORT).show();
                return;
            }

            int urgencyId = urgencyGroup.getCheckedRadioButtonId();
            if (urgencyId == -1) {
                Toast.makeText(this, R.string.urgency_required, Toast.LENGTH_SHORT).show();
                return;
            }
            String urgency;
            if (urgencyId == R.id.radio_low) {
                urgency = getString(R.string.urgency_low);
            } else if (urgencyId == R.id.radio_medium) {
                urgency = getString(R.string.urgency_medium);
            } else if (urgencyId == R.id.radio_high) {
                urgency = getString(R.string.urgency_high);
            } else {
                urgency = getString(R.string.urgency_critical);
            }

            String description = editDescription.getText().toString().trim();
            if (description.isEmpty()) {
                Toast.makeText(this, R.string.description_required, Toast.LENGTH_SHORT).show();
                return;
            }

            InMemoryCaseStore.add(email, species, speciesOther, tags, urgency, description);
            Toast.makeText(this, R.string.report_submitted, Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(ReportFormActivity.this, HomeActivity.class);
            intent.putExtra("email", email);
            intent.putExtra("role", role);
            intent.putExtra("openTab", "reports");
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}
