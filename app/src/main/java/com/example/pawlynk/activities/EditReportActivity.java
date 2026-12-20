package com.example.pawlynk.activities;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.pawlynk.R;
import com.example.pawlynk.data.InMemoryCaseStore;
import com.example.pawlynk.models.Case;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;

/** Edit report — single prefilled form (mockup 29, D19). */
public class EditReportActivity extends AppCompatActivity {

    private static final int MAX_PHOTOS = 5;

    private Case caseItem;
    private LinearLayout photoRow;
    private TextView speciesDog;
    private TextView speciesCat;
    private TextView speciesOther;
    private com.google.android.material.textfield.TextInputLayout tilSpeciesOther;
    private EditText editSpeciesOther;
    private TextView tvLocationValue;
    private EditText editDescription;

    private TextView[] chips;
    private String[] chipLabels;
    private final boolean[] chipSelected = new boolean[7];

    private TextView urgencyLow;
    private TextView urgencyMedium;
    private TextView urgencyHigh;
    private TextView urgencyCritical;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_report);

        caseItem = InMemoryCaseStore.getById(getIntent().getStringExtra("case_id"));
        if (caseItem == null) {
            Toast.makeText(this, R.string.case_not_found, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        findViewById(R.id.img_back).setOnClickListener(v -> finish());

        photoRow = findViewById(R.id.photo_row);
        speciesDog = findViewById(R.id.species_dog);
        speciesCat = findViewById(R.id.species_cat);
        speciesOther = findViewById(R.id.species_other);
        tilSpeciesOther = findViewById(R.id.til_species_other);
        editSpeciesOther = findViewById(R.id.edit_species_other);
        tvLocationValue = findViewById(R.id.tv_location_value);
        editDescription = findViewById(R.id.edit_description);

        int[] chipIds = {R.id.chip_stray, R.id.chip_abandoned, R.id.chip_injured,
                R.id.chip_abused, R.id.chip_malnourished, R.id.chip_sick, R.id.chip_other};
        int[] labelIds = {R.string.tag_stray, R.string.tag_abandoned, R.string.tag_injured,
                R.string.tag_abused, R.string.tag_malnourished, R.string.tag_sick, R.string.tag_other};
        chips = new TextView[chipIds.length];
        chipLabels = new String[chips.length];
        for (int i = 0; i < chipIds.length; i++) {
            chips[i] = findViewById(chipIds[i]);
            chipLabels[i] = getString(labelIds[i]);
            final int index = i;
            chips[i].setOnClickListener(v -> {
                chipSelected[index] = !chipSelected[index];
                renderChip(index);
            });
        }

        urgencyLow = findViewById(R.id.urgency_low);
        urgencyMedium = findViewById(R.id.urgency_medium);
        urgencyHigh = findViewById(R.id.urgency_high);
        urgencyCritical = findViewById(R.id.urgency_critical);
        urgencyLow.setOnClickListener(v -> selectUrgency(urgencyLow, getString(R.string.urgency_low)));
        urgencyMedium.setOnClickListener(v -> selectUrgency(urgencyMedium, getString(R.string.urgency_medium)));
        urgencyHigh.setOnClickListener(v -> selectUrgency(urgencyHigh, getString(R.string.urgency_high)));
        urgencyCritical.setOnClickListener(v -> selectUrgency(urgencyCritical, getString(R.string.urgency_critical)));

        speciesDog.setOnClickListener(v -> selectSpecies(getString(R.string.species_dog)));
        speciesCat.setOnClickListener(v -> selectSpecies(getString(R.string.species_cat)));
        speciesOther.setOnClickListener(v -> selectSpecies(getString(R.string.species_other)));

        findViewById(R.id.btn_change_location).setOnClickListener(v -> showLocationDialog());
        findViewById(R.id.btn_save_changes).setOnClickListener(v -> save());

        restoreFromCase();
    }

    private void restoreFromCase() {
        editDescription.setText(caseItem.getDescription());
        tvLocationValue.setText(caseItem.getLocation());
        selectSpecies(caseItem.getSpecies());
        editSpeciesOther.setText(caseItem.getSpeciesOther());

        for (int i = 0; i < chips.length; i++) {
            chipSelected[i] = caseItem.getConditionTags().contains(chipLabels[i]);
            renderChip(i);
        }

        String urgency = caseItem.getUrgency();
        if (getString(R.string.urgency_low).equals(urgency)) {
            selectUrgency(urgencyLow, urgency);
        } else if (getString(R.string.urgency_medium).equals(urgency)) {
            selectUrgency(urgencyMedium, urgency);
        } else if (getString(R.string.urgency_high).equals(urgency)) {
            selectUrgency(urgencyHigh, urgency);
        } else if (getString(R.string.urgency_critical).equals(urgency)) {
            selectUrgency(urgencyCritical, urgency);
        }

        renderPhotos();
    }

    private void renderPhotos() {
        photoRow.removeAllViews();
        for (int i = 0; i < caseItem.getPhotoCount(); i++) {
            FrameLayout tile = new FrameLayout(this);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(72), dp(72));
            lp.setMarginEnd(dp(8));
            tile.setLayoutParams(lp);
            tile.setBackgroundResource(R.drawable.bg_tile_filled);

            ImageView icon = new ImageView(this);
            icon.setImageResource(R.drawable.ic_photo);
            icon.setColorFilter(ContextCompat.getColor(this, R.color.primary_mid));
            FrameLayout.LayoutParams iconLp = new FrameLayout.LayoutParams(dp(28), dp(28));
            iconLp.gravity = Gravity.CENTER;
            tile.addView(icon, iconLp);
            photoRow.addView(tile);
        }
        if (caseItem.getPhotoCount() < MAX_PHOTOS) {
            FrameLayout add = new FrameLayout(this);
            add.setLayoutParams(new LinearLayout.LayoutParams(dp(72), dp(72)));
            add.setBackgroundResource(R.drawable.bg_dashed_border);

            ImageView plus = new ImageView(this);
            plus.setImageResource(R.drawable.ic_add);
            plus.setColorFilter(ContextCompat.getColor(this, R.color.primary));
            FrameLayout.LayoutParams plusLp = new FrameLayout.LayoutParams(dp(28), dp(28));
            plusLp.gravity = Gravity.CENTER;
            add.addView(plus, plusLp);
            add.setOnClickListener(v -> {
                caseItem.setPhotoCount(caseItem.getPhotoCount() + 1);
                renderPhotos();
            });
            photoRow.addView(add);
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void selectSpecies(String species) {
        caseItem.setSpecies(species);
        boolean isDog = getString(R.string.species_dog).equals(species);
        boolean isCat = getString(R.string.species_cat).equals(species);
        boolean isOther = getString(R.string.species_other).equals(species);

        speciesDog.setBackgroundResource(isDog ? R.drawable.bg_tile_soft : R.drawable.bg_card);
        speciesDog.setTextColor(ContextCompat.getColor(this,
                isDog ? R.color.primary : R.color.text_primary));
        speciesCat.setBackgroundResource(isCat ? R.drawable.bg_tile_soft : R.drawable.bg_card);
        speciesCat.setTextColor(ContextCompat.getColor(this,
                isCat ? R.color.primary : R.color.text_primary));
        speciesOther.setBackgroundResource(isOther ? R.drawable.bg_tile_soft : R.drawable.bg_card);
        speciesOther.setTextColor(ContextCompat.getColor(this,
                isOther ? R.color.primary : R.color.text_primary));

        tilSpeciesOther.setVisibility(isOther ? View.VISIBLE : View.GONE);
    }

    private void renderChip(int index) {
        if (chipSelected[index]) {
            chips[index].setBackgroundResource(R.drawable.bg_tile_soft);
            chips[index].setTextColor(ContextCompat.getColor(this, R.color.primary));
            chips[index].setText("✓ " + chipLabels[index]);
        } else {
            chips[index].setBackgroundResource(R.drawable.bg_card);
            chips[index].setTextColor(ContextCompat.getColor(this, R.color.text_primary));
            chips[index].setText(chipLabels[index]);
        }
    }

    private void selectUrgency(TextView selected, String urgency) {
        caseItem.setUrgency(urgency);
        urgencyLow.setBackgroundResource(R.drawable.bg_card);
        urgencyMedium.setBackgroundResource(R.drawable.bg_card);
        urgencyHigh.setBackgroundResource(R.drawable.bg_card);
        urgencyCritical.setBackgroundResource(R.drawable.bg_card);
        selected.setBackgroundResource(R.drawable.bg_tile_soft);
    }

    private void showLocationDialog() {
        final EditText input = new EditText(this);
        input.setHint(R.string.location_change_hint);
        input.setText(caseItem.getLocation());
        input.setSelection(input.getText().length());
        LinearLayout wrapper = new LinearLayout(this);
        int pad = dp(24);
        wrapper.setPadding(pad, 0, pad, 0);
        wrapper.addView(input, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.change_location)
                .setView(wrapper)
                .setPositiveButton(R.string.ok, (dialog, which) -> {
                    String value = input.getText().toString().trim();
                    if (!value.isEmpty()) {
                        caseItem.setLocation(value);
                        tvLocationValue.setText(value);
                    }
                })
                .setNegativeButton(R.string.go_back, null)
                .show();
    }

    private void save() {
        caseItem.setSpeciesOther(editSpeciesOther.getText().toString().trim());
        if (getString(R.string.species_other).equals(caseItem.getSpecies())
                && caseItem.getSpeciesOther().isEmpty()) {
            Toast.makeText(this, R.string.species_other_required, Toast.LENGTH_SHORT).show();
            return;
        }

        ArrayList<String> selected = new ArrayList<>();
        for (int i = 0; i < chips.length; i++) {
            if (chipSelected[i]) {
                selected.add(chipLabels[i]);
            }
        }
        if (selected.isEmpty()) {
            Toast.makeText(this, R.string.condition_required, Toast.LENGTH_SHORT).show();
            return;
        }
        caseItem.setConditionTags(selected);

        if (caseItem.getUrgency().isEmpty()) {
            Toast.makeText(this, R.string.urgency_required, Toast.LENGTH_SHORT).show();
            return;
        }
        if (caseItem.getLocation().isEmpty()) {
            Toast.makeText(this, R.string.location_required, Toast.LENGTH_SHORT).show();
            return;
        }

        String description = editDescription.getText().toString().trim();
        if (description.isEmpty()) {
            Toast.makeText(this, R.string.description_required, Toast.LENGTH_SHORT).show();
            return;
        }
        caseItem.setDescription(description);

        Toast.makeText(this, R.string.changes_saved, Toast.LENGTH_SHORT).show();
        finish();
    }
}
