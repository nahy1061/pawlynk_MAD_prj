package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;
import com.example.pawlynk.adapters.CaseAdapter;
import com.example.pawlynk.data.InMemoryCaseStore;
import com.example.pawlynk.models.Case;
import com.example.pawlynk.models.ReportDraft;

import java.util.concurrent.TimeUnit;

public class PossibleDuplicateActivity extends AppCompatActivity {

    private ReportDraft draft;
    private Case duplicate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_possible_duplicate);

        draft = (ReportDraft) getIntent().getSerializableExtra("draft");
        if (draft == null) {
            draft = new ReportDraft();
        }
        String dupCaseId = getIntent().getStringExtra("dup_case_id");
        duplicate = InMemoryCaseStore.getById(dupCaseId);

        ReportWizardUi.bindHeader(this, 4);

        if (duplicate != null) {
            TextView tvTitle = findViewById(R.id.tv_dup_title);
            TextView tvStatus = findViewById(R.id.tv_dup_status);
            TextView tvTime = findViewById(R.id.tv_dup_time);
            TextView tvDistance = findViewById(R.id.tv_dup_distance);

            tvTitle.setText(buildTitle(duplicate));
            CaseAdapter.bindStatusBadge(this, tvStatus, duplicate.getStatus());
            tvTime.setText(formatRelativeTime(duplicate.getCreatedAt()));
            tvDistance.setText(getString(R.string.distance_format, mockDistance(duplicate)));
        }

        findViewById(R.id.btn_view_existing).setOnClickListener(v -> {
            // Interim: opens the Reports list; the case-detail screen (18)
            // arrives with chunk 2 of the reporter screens.
            Intent intent = new Intent(this, HomeActivity.class);
            intent.putExtra("email", draft.getEmail());
            intent.putExtra("role", draft.getRole());
            intent.putExtra("openTab", "reports");
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        findViewById(R.id.btn_different).setOnClickListener(v ->
                ReportStep4Activity.submitAndConfirm(this, draft));
    }

    private String buildTitle(Case c) {
        StringBuilder title = new StringBuilder();
        if (!c.getConditionTags().isEmpty()) {
            title.append(c.getConditionTags().get(0)).append(' ');
        }
        String species = c.getSpecies();
        if ("Other".equals(species) && c.getSpeciesOther() != null
                && !c.getSpeciesOther().isEmpty()) {
            species = c.getSpeciesOther();
        }
        title.append(species);
        if (c.getLocation() != null && !c.getLocation().isEmpty()) {
            title.append(" - ").append(c.getLocation());
        }
        return title.toString();
    }

    private String formatRelativeTime(long createdAt) {
        long minutes = TimeUnit.MILLISECONDS.toMinutes(
                System.currentTimeMillis() - createdAt);
        if (minutes < 1) {
            return getString(R.string.time_just_now);
        }
        if (minutes < 60) {
            return getString(R.string.time_minutes_format, minutes);
        }
        long hours = TimeUnit.MILLISECONDS.toHours(System.currentTimeMillis() - createdAt);
        if (hours == 1) {
            return getString(R.string.time_hour_format);
        }
        return getString(R.string.time_hours_format, hours);
    }

    /** Deterministic mock distance within the 200 m duplicate window (no GPS). */
    private int mockDistance(Case c) {
        return 10 + Math.abs(c.getCaseId().hashCode() % 190);
    }
}
