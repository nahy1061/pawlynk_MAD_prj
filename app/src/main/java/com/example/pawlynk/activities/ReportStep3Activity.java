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
import com.example.pawlynk.models.ReportDraft;

public class ReportStep3Activity extends AppCompatActivity {

    private static final String DEMO_LOCATION = "F-7 Markaz, Islamabad";

    private ReportDraft draft;
    private EditText editSearch;
    private TextView tvPinned;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_step3);

        draft = (ReportDraft) getIntent().getSerializableExtra("draft");
        if (draft == null) {
            draft = new ReportDraft();
        }

        ReportWizardUi.bindHeader(this, 3);

        editSearch = findViewById(R.id.edit_search);
        tvPinned = findViewById(R.id.tv_pinned_location);

        editSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                draft.setLocation(s.toString().trim());
                renderPinned();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        findViewById(R.id.btn_current_location).setOnClickListener(v -> {
            editSearch.setText(DEMO_LOCATION);
            Toast.makeText(this, getString(R.string.location_demo_set, DEMO_LOCATION),
                    Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_continue).setOnClickListener(v -> onContinue());

        if (!draft.getLocation().isEmpty()) {
            editSearch.setText(draft.getLocation());
        }
        renderPinned();
    }

    private void renderPinned() {
        if (draft.getLocation().isEmpty()) {
            tvPinned.setText(R.string.location_not_set);
            tvPinned.setTextColor(getResources().getColor(R.color.text_secondary));
        } else {
            tvPinned.setText(draft.getLocation());
            tvPinned.setTextColor(getResources().getColor(R.color.text_primary));
        }
    }

    private void onContinue() {
        if (draft.getLocation().isEmpty()) {
            Toast.makeText(this, R.string.location_required, Toast.LENGTH_SHORT).show();
            return;
        }
        Intent intent = new Intent(this, ReportStep4Activity.class);
        intent.putExtra("draft", draft);
        startActivity(intent);
    }
}
