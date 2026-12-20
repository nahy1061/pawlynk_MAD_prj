package com.example.pawlynk.activities;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;
import com.example.pawlynk.models.ReportDraft;
import com.google.android.material.textfield.TextInputLayout;

public class ReportStep1Activity extends AppCompatActivity {

    private static final int MAX_PHOTOS = 5;

    private ReportDraft draft;

    private final FrameLayout[] tiles = new FrameLayout[MAX_PHOTOS];
    private final LinearLayout[] contents = new LinearLayout[MAX_PHOTOS];
    private final ImageView[] icons = new ImageView[MAX_PHOTOS];
    private final TextView[] labels = new TextView[MAX_PHOTOS];
    private final ImageView[] closes = new ImageView[MAX_PHOTOS];

    private TextView speciesDog;
    private TextView speciesCat;
    private TextView speciesOther;
    private TextInputLayout tilSpeciesOther;
    private EditText editSpeciesOther;
    private TextView tvPhotosCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_step1);

        draft = (ReportDraft) getIntent().getSerializableExtra("draft");
        if (draft == null) {
            draft = new ReportDraft();
        }
        if (draft.getEmail() == null) {
            draft.setEmail(getIntent().getStringExtra("email"));
            draft.setRole(getIntent().getStringExtra("role"));
        }

        ReportWizardUi.bindHeader(this, 1);

        int[] tileIds = {R.id.tile_photo_1, R.id.tile_photo_2, R.id.tile_photo_3,
                R.id.tile_photo_4, R.id.tile_photo_5};
        int[] contentIds = {R.id.tile_content_1, R.id.tile_content_2, R.id.tile_content_3,
                R.id.tile_content_4, R.id.tile_content_5};
        int[] iconIds = {R.id.tile_icon_1, R.id.tile_icon_2, R.id.tile_icon_3,
                R.id.tile_icon_4, R.id.tile_icon_5};
        int[] labelIds = {R.id.tile_label_1, R.id.tile_label_2, R.id.tile_label_3,
                R.id.tile_label_4, R.id.tile_label_5};
        int[] closeIds = {R.id.tile_close_1, R.id.tile_close_2, R.id.tile_close_3,
                R.id.tile_close_4, R.id.tile_close_5};
        for (int i = 0; i < MAX_PHOTOS; i++) {
            tiles[i] = findViewById(tileIds[i]);
            contents[i] = findViewById(contentIds[i]);
            icons[i] = findViewById(iconIds[i]);
            labels[i] = findViewById(labelIds[i]);
            closes[i] = findViewById(closeIds[i]);
        }

        tvPhotosCount = findViewById(R.id.tv_photos_count);
        speciesDog = findViewById(R.id.species_dog);
        speciesCat = findViewById(R.id.species_cat);
        speciesOther = findViewById(R.id.species_other);
        tilSpeciesOther = findViewById(R.id.til_species_other);
        editSpeciesOther = findViewById(R.id.edit_species_other);

        for (int i = 0; i < MAX_PHOTOS; i++) {
            final int index = i;
            tiles[i].setOnClickListener(v -> {
                if (index == draft.getPhotoCount() && draft.getPhotoCount() < MAX_PHOTOS) {
                    draft.setPhotoCount(draft.getPhotoCount() + 1);
                    renderPhotos();
                }
            });
            closes[i].setOnClickListener(v -> {
                if (index < draft.getPhotoCount()) {
                    draft.setPhotoCount(draft.getPhotoCount() - 1);
                    renderPhotos();
                }
            });
        }

        speciesDog.setOnClickListener(v -> selectSpecies(getString(R.string.species_dog)));
        speciesCat.setOnClickListener(v -> selectSpecies(getString(R.string.species_cat)));
        speciesOther.setOnClickListener(v -> selectSpecies(getString(R.string.species_other)));

        findViewById(R.id.btn_continue).setOnClickListener(v -> onContinue());

        if (draft.getSpecies().isEmpty()) {
            selectSpecies(getString(R.string.species_dog));
        } else {
            selectSpecies(draft.getSpecies());
            if (getString(R.string.species_other).equals(draft.getSpecies())) {
                editSpeciesOther.setText(draft.getSpeciesOther());
            }
        }
        renderPhotos();
    }

    private void renderPhotos() {
        int count = draft.getPhotoCount();
        for (int i = 0; i < MAX_PHOTOS; i++) {
            if (i < count) {
                tiles[i].setBackgroundResource(R.drawable.bg_tile_filled);
                contents[i].setVisibility(View.VISIBLE);
                icons[i].setImageResource(R.drawable.ic_photo);
                icons[i].setColorFilter(getResources().getColor(R.color.primary_mid));
                labels[i].setText(getString(R.string.photo_label_format, i + 1));
                labels[i].setTextColor(getResources().getColor(R.color.text_secondary));
                closes[i].setVisibility(View.VISIBLE);
                closes[i].setBackgroundResource(R.drawable.bg_circle_primary);
                closes[i].setColorFilter(Color.WHITE);
            } else if (i == count) {
                tiles[i].setBackgroundResource(R.drawable.bg_dashed_border);
                contents[i].setVisibility(View.VISIBLE);
                icons[i].setImageResource(R.drawable.ic_add);
                icons[i].setColorFilter(getResources().getColor(R.color.primary));
                labels[i].setText(R.string.add_photo);
                labels[i].setTextColor(getResources().getColor(R.color.primary));
                closes[i].setVisibility(View.GONE);
            } else {
                tiles[i].setBackgroundResource(R.drawable.bg_dashed_border_muted);
                contents[i].setVisibility(View.GONE);
                closes[i].setVisibility(View.GONE);
            }
        }
        tvPhotosCount.setText(getString(R.string.photos_count_format, count));
    }

    private void selectSpecies(String species) {
        draft.setSpecies(species);
        boolean isDog = getString(R.string.species_dog).equals(species);
        boolean isCat = getString(R.string.species_cat).equals(species);
        boolean isOther = getString(R.string.species_other).equals(species);

        speciesDog.setBackgroundResource(isDog ? R.drawable.bg_tile_soft : R.drawable.bg_card);
        speciesDog.setTextColor(getResources().getColor(isDog ? R.color.primary : R.color.text_primary));
        speciesCat.setBackgroundResource(isCat ? R.drawable.bg_tile_soft : R.drawable.bg_card);
        speciesCat.setTextColor(getResources().getColor(isCat ? R.color.primary : R.color.text_primary));
        speciesOther.setBackgroundResource(isOther ? R.drawable.bg_tile_soft : R.drawable.bg_card);
        speciesOther.setTextColor(getResources().getColor(isOther ? R.color.primary : R.color.text_primary));

        tilSpeciesOther.setVisibility(isOther ? View.VISIBLE : View.GONE);
    }

    private void onContinue() {
        if (draft.getPhotoCount() < 1) {
            Toast.makeText(this, R.string.photos_required, Toast.LENGTH_SHORT).show();
            return;
        }
        if (draft.getSpecies().isEmpty()) {
            Toast.makeText(this, R.string.species_required, Toast.LENGTH_SHORT).show();
            return;
        }
        if (getString(R.string.species_other).equals(draft.getSpecies())
                && editSpeciesOther.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, R.string.species_other_required, Toast.LENGTH_SHORT).show();
            return;
        }
        draft.setSpeciesOther(editSpeciesOther.getText().toString().trim());

        Intent intent = new Intent(this, ReportStep2Activity.class);
        intent.putExtra("draft", draft);
        startActivity(intent);
    }
}
