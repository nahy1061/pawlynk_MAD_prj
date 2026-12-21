package com.example.pawlynk.activities;

import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.pawlynk.R;
import com.example.pawlynk.adapters.CaseAdapter;
import com.example.pawlynk.data.InMemoryCaseStore;
import com.example.pawlynk.models.Case;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/**
 * Case details — one screen, three states (D19):
 * Pending (edit/cancel), Active (rescuer card + progress timeline),
 * closed statuses (details only).
 */
public class CaseDetailsActivity extends AppCompatActivity {

    private String caseId;
    private Case caseItem;

    private TextView tvTitle;
    private TextView tvStatus;
    private LinearLayout urgencyPill;
    private View urgencyDot;
    private TextView tvUrgencyLabel;
    private TextView tvDescription;
    private TextView tvLocation;
    private TextView tvPendingHelper;
    private LinearLayout rescuerCard;
    private LinearLayout timelineGroup;
    private Button btnEdit;
    private Button btnCancel;
    private Button btnDemo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_case_details);

        caseId = getIntent().getStringExtra("case_id");

        findViewById(R.id.img_back).setOnClickListener(v -> finish());
        findViewById(R.id.btn_message).setOnClickListener(v -> {
            Intent intent = new Intent(this, ChatActivity.class);
            intent.putExtra("case_id", caseId);
            startActivity(intent);
        });

        tvTitle = findViewById(R.id.tv_case_title);
        tvStatus = findViewById(R.id.tv_case_status);
        urgencyPill = findViewById(R.id.urgency_pill);
        urgencyDot = findViewById(R.id.urgency_dot);
        tvUrgencyLabel = findViewById(R.id.tv_urgency_label);
        tvDescription = findViewById(R.id.tv_case_description);
        tvLocation = findViewById(R.id.tv_case_location);
        tvPendingHelper = findViewById(R.id.tv_pending_helper);
        rescuerCard = findViewById(R.id.rescuer_card);
        timelineGroup = findViewById(R.id.timeline_group);
        btnEdit = findViewById(R.id.btn_edit_report);
        btnCancel = findViewById(R.id.btn_cancel_report);

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(this, EditReportActivity.class);
            intent.putExtra("case_id", caseId);
            startActivity(intent);
        });
        btnCancel.setOnClickListener(v -> showCancelDialog());

        btnDemo = findViewById(R.id.btn_demo_advance);
        btnDemo.setOnClickListener(v -> {
            // D20 temporary: Pending -> Active -> Completed (removed with rescuer flow).
            if (Case.STATUS_PENDING.equals(caseItem.getStatus())) {
                caseItem.setStatus(Case.STATUS_ACTIVE);
            } else if (Case.STATUS_ACTIVE.equals(caseItem.getStatus())) {
                caseItem.setStatus(Case.STATUS_COMPLETED);
            }
            Toast.makeText(this, R.string.demo_status_updated, Toast.LENGTH_SHORT).show();
            bind();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        bind();
    }

    private void bind() {
        caseItem = InMemoryCaseStore.getById(caseId);
        if (caseItem == null) {
            Toast.makeText(this, R.string.case_not_found, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        tvTitle.setText(CaseAdapter.buildTitle(caseItem));
        CaseAdapter.bindStatusBadge(this, tvStatus, caseItem.getStatus());
        bindUrgency(caseItem.getUrgency());
        tvDescription.setText(caseItem.getDescription());
        tvLocation.setText(caseItem.getLocation());

        String status = caseItem.getStatus();
        boolean isPending = Case.STATUS_PENDING.equals(status);
        boolean isActive = Case.STATUS_ACTIVE.equals(status);
        boolean isCompleted = Case.STATUS_COMPLETED.equals(status);

        tvPendingHelper.setVisibility(isPending ? View.VISIBLE : View.GONE);
        btnEdit.setVisibility(isPending ? View.VISIBLE : View.GONE);
        btnCancel.setVisibility(isPending ? View.VISIBLE : View.GONE);

        rescuerCard.setVisibility((isActive || isCompleted) ? View.VISIBLE : View.GONE);
        timelineGroup.setVisibility((isActive || isCompleted) ? View.VISIBLE : View.GONE);

        if (isActive || isCompleted) {
            bindTimeline(isCompleted);
        }

        if (isPending) {
            btnDemo.setVisibility(View.VISIBLE);
            btnDemo.setText(R.string.demo_advance_claim);
        } else if (isActive) {
            btnDemo.setVisibility(View.VISIBLE);
            btnDemo.setText(R.string.demo_advance_complete);
        } else {
            btnDemo.setVisibility(View.GONE);
        }
    }

    private void bindUrgency(String urgency) {
        int soft;
        int strong;
        int dotDrawable;
        if (getString(R.string.urgency_low).equals(urgency)) {
            soft = R.color.success_soft;
            strong = R.color.success;
            dotDrawable = R.drawable.bg_dot_low;
        } else if (getString(R.string.urgency_medium).equals(urgency)) {
            soft = R.color.info_soft;
            strong = R.color.info;
            dotDrawable = R.drawable.bg_dot_medium;
        } else if (getString(R.string.urgency_high).equals(urgency)) {
            soft = R.color.warning_soft;
            strong = R.color.warning;
            dotDrawable = R.drawable.bg_dot_high;
        } else {
            soft = R.color.error_soft;
            strong = R.color.error;
            dotDrawable = R.drawable.bg_dot_critical;
        }
        GradientDrawable pill = new GradientDrawable();
        pill.setColor(ContextCompat.getColor(this, soft));
        pill.setCornerRadius(getResources().getDimensionPixelSize(R.dimen.badge_radius));
        urgencyPill.setBackground(pill);
        urgencyDot.setBackgroundResource(dotDrawable);
        tvUrgencyLabel.setText(urgency);
        tvUrgencyLabel.setTextColor(ContextCompat.getColor(this, strong));
    }

    /**
     * Timeline states are simulated from createdAt (no real claim data yet, D19):
     * Reported at creation, claimed 15 min later, in progress now, rescued when
     * the case is completed.
     */
    private void bindTimeline(boolean completed) {
        TextView tvStep1Time = findViewById(R.id.tv_step1_time);
        TextView tvStep2Time = findViewById(R.id.tv_step2_time);
        TextView tvStep4Title = findViewById(R.id.tv_step4_title);
        TextView tvStep4Time = findViewById(R.id.tv_step4_time);

        tvStep1Time.setText(formatDateTime(caseItem.getCreatedAt()));
        tvStep2Time.setText(formatDateTime(caseItem.getCreatedAt()
                + TimeUnit.MINUTES.toMillis(15)));

        if (completed) {
            // Completed cases show the final step with its completion time.
            tvStep4Title.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
            tvStep4Time.setText(formatDateTime(caseItem.getCreatedAt()));
        } else {
            tvStep4Title.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
            tvStep4Time.setText("");
        }
    }

    private String formatDateTime(long timestamp) {
        Calendar then = Calendar.getInstance();
        then.setTimeInMillis(timestamp);
        Calendar today = Calendar.getInstance();
        SimpleDateFormat time = new SimpleDateFormat("h:mm a", Locale.getDefault());
        String clock = time.format(new Date(timestamp));
        if (then.get(Calendar.YEAR) == today.get(Calendar.YEAR)
                && then.get(Calendar.DAY_OF_YEAR) == today.get(Calendar.DAY_OF_YEAR)) {
            return getString(R.string.time_today) + ", " + clock;
        }
        return CaseAdapter.formatDate(this, timestamp) + ", " + clock;
    }

    private void showCancelDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_cancel_report, null);
        MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(this)
                .setView(dialogView)
                .setCancelable(true);
        final androidx.appcompat.app.AlertDialog dialog = builder.create();

        dialogView.findViewById(R.id.btn_confirm_cancel).setOnClickListener(v -> {
            caseItem.setStatus(Case.STATUS_CANCELLED);
            Toast.makeText(this, R.string.report_cancelled, Toast.LENGTH_SHORT).show();
            dialog.dismiss();
            finish();
        });
        dialogView.findViewById(R.id.btn_keep_report).setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }
}
