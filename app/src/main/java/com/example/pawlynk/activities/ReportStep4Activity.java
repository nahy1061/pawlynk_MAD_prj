package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;
import com.example.pawlynk.data.InMemoryCaseStore;
import com.example.pawlynk.models.Case;
import com.example.pawlynk.models.ReportDraft;

public class ReportStep4Activity extends AppCompatActivity {

    private ReportDraft draft;
    private EditText editDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_step4);

        draft = (ReportDraft) getIntent().getSerializableExtra("draft");
        if (draft == null) {
            draft = new ReportDraft();
        }

        ReportWizardUi.bindHeader(this, 4);

        editDescription = findViewById(R.id.edit_description);
        editDescription.setText(draft.getDescription());
        editDescription.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                draft.setDescription(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        renderReview();
        findViewById(R.id.btn_submit).setOnClickListener(v -> onSubmit());
    }

    private void renderReview() {
        TextView tvPhotos = findViewById(R.id.tv_review_photos);
        TextView tvSpecies = findViewById(R.id.tv_review_species);
        TextView tvCondition = findViewById(R.id.tv_review_condition);
        TextView tvUrgency = findViewById(R.id.tv_review_urgency);
        TextView tvLocation = findViewById(R.id.tv_review_location);

        tvPhotos.setText(getString(R.string.review_photos_format, draft.getPhotoCount()));
        tvSpecies.setText(draft.getSpeciesDisplay());
        tvCondition.setText(android.text.TextUtils.join(", ", draft.getConditions()));
        tvUrgency.setText(draft.getUrgency());
        tvLocation.setText(draft.getLocation());
    }

    private void onSubmit() {
        draft.setDescription(editDescription.getText().toString().trim());
        if (draft.getDescription().isEmpty()) {
            Toast.makeText(this, R.string.description_required, Toast.LENGTH_SHORT).show();
            return;
        }

        Case duplicate = InMemoryCaseStore.findRecentOpenCase();
        if (duplicate != null) {
            Intent intent = new Intent(this, PossibleDuplicateActivity.class);
            intent.putExtra("draft", draft);
            intent.putExtra("dup_case_id", duplicate.getCaseId());
            startActivity(intent);
            return;
        }
        submitAndConfirm();
    }

    /** Saves the draft as a new case and opens the confirmation screen. */
    static void submitAndConfirm(AppCompatActivity activity, ReportDraft draft) {
        InMemoryCaseStore.add(draft);

        Intent intent = new Intent(activity, ReportConfirmationActivity.class);
        intent.putExtra("email", draft.getEmail());
        intent.putExtra("role", draft.getRole());
        activity.startActivity(intent);
    }

    private void submitAndConfirm() {
        submitAndConfirm(this, draft);
    }
}
