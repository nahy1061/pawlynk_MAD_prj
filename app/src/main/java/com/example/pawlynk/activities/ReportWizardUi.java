package com.example.pawlynk.activities;

import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;

/** Shared header + progress-bar wiring for the report wizard (D18). */
final class ReportWizardUi {

    private ReportWizardUi() {
    }

    static void bindHeader(AppCompatActivity activity, int step) {
        activity.findViewById(R.id.img_back).setOnClickListener(v -> activity.finish());

        TextView stepLabel = activity.findViewById(R.id.tv_step_label);
        stepLabel.setText(activity.getString(R.string.step_format, step));

        int[] segments = {R.id.progress_1, R.id.progress_2, R.id.progress_3, R.id.progress_4};
        for (int i = 0; i < segments.length; i++) {
            activity.findViewById(segments[i]).setBackgroundResource(
                    i < step ? R.drawable.bg_progress_filled : R.drawable.bg_progress_empty);
        }
    }
}
