package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;
import com.example.pawlynk.models.ReportDraft;

import java.util.ArrayList;

public class ReportStep2Activity extends AppCompatActivity {

    private ReportDraft draft;

    private TextView[] chips;
    private String[] chipLabels;
    private final boolean[] chipSelected = new boolean[7];

    private LinearLayout cardLow;
    private LinearLayout cardMedium;
    private LinearLayout cardHigh;
    private LinearLayout cardCritical;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_step2);

        draft = (ReportDraft) getIntent().getSerializableExtra("draft");
        if (draft == null) {
            draft = new ReportDraft();
        }

        ReportWizardUi.bindHeader(this, 2);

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
            chips[i].setOnClickListener(v -> toggleChip(index));
        }

        cardLow = findViewById(R.id.card_low);
        cardMedium = findViewById(R.id.card_medium);
        cardHigh = findViewById(R.id.card_high);
        cardCritical = findViewById(R.id.card_critical);

        cardLow.setOnClickListener(v -> selectUrgency(cardLow, getString(R.string.urgency_low)));
        cardMedium.setOnClickListener(v -> selectUrgency(cardMedium, getString(R.string.urgency_medium)));
        cardHigh.setOnClickListener(v -> selectUrgency(cardHigh, getString(R.string.urgency_high)));
        cardCritical.setOnClickListener(v -> selectUrgency(cardCritical, getString(R.string.urgency_critical)));

        findViewById(R.id.btn_continue).setOnClickListener(v -> onContinue());

        restoreState();
    }

    private void restoreState() {
        ArrayList<String> saved = draft.getConditions();
        for (int i = 0; i < chips.length; i++) {
            chipSelected[i] = saved.contains(chipLabels[i]);
            renderChip(i);
        }
        String urgency = draft.getUrgency();
        if (getString(R.string.urgency_low).equals(urgency)) {
            selectUrgency(cardLow, urgency);
        } else if (getString(R.string.urgency_medium).equals(urgency)) {
            selectUrgency(cardMedium, urgency);
        } else if (getString(R.string.urgency_high).equals(urgency)) {
            selectUrgency(cardHigh, urgency);
        } else if (getString(R.string.urgency_critical).equals(urgency)) {
            selectUrgency(cardCritical, urgency);
        }
    }

    private void toggleChip(int index) {
        chipSelected[index] = !chipSelected[index];
        renderChip(index);
    }

    private void renderChip(int index) {
        if (chipSelected[index]) {
            chips[index].setBackgroundResource(R.drawable.bg_tile_soft);
            chips[index].setTextColor(getResources().getColor(R.color.primary));
            chips[index].setText("✓ " + chipLabels[index]);
        } else {
            chips[index].setBackgroundResource(R.drawable.bg_card);
            chips[index].setTextColor(getResources().getColor(R.color.text_primary));
            chips[index].setText(chipLabels[index]);
        }
    }

    private void selectUrgency(LinearLayout selected, String urgency) {
        draft.setUrgency(urgency);
        cardLow.setBackgroundResource(R.drawable.bg_card);
        cardMedium.setBackgroundResource(R.drawable.bg_card);
        cardHigh.setBackgroundResource(R.drawable.bg_card);
        cardCritical.setBackgroundResource(R.drawable.bg_card);
        selected.setBackgroundResource(R.drawable.bg_tile_soft);
    }

    private void onContinue() {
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
        if (draft.getUrgency().isEmpty()) {
            Toast.makeText(this, R.string.urgency_required, Toast.LENGTH_SHORT).show();
            return;
        }
        draft.getConditions().clear();
        draft.getConditions().addAll(selected);

        Intent intent = new Intent(this, ReportStep3Activity.class);
        intent.putExtra("draft", draft);
        startActivity(intent);
    }
}
