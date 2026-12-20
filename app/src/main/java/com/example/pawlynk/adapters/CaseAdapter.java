package com.example.pawlynk.adapters;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.example.pawlynk.R;
import com.example.pawlynk.models.Case;

import java.util.List;

public class CaseAdapter extends BaseAdapter {

    private final Context context;
    private final List<Case> cases;

    public CaseAdapter(Context context, List<Case> cases) {
        this.context = context;
        this.cases = cases;
    }

    @Override
    public int getCount() {
        return cases.size();
    }

    @Override
    public Object getItem(int position) {
        return cases.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.list_item_case, parent, false);
        }

        Case c = cases.get(position);

        TextView tvTitle = view.findViewById(R.id.tv_case_title);
        TextView tvTags = view.findViewById(R.id.tv_case_tags);
        TextView tvMeta = view.findViewById(R.id.tv_case_meta);
        TextView tvStatus = view.findViewById(R.id.tv_case_status);

        String title = c.getSpecies();
        if ("Other".equals(c.getSpecies()) && !TextUtils.isEmpty(c.getSpeciesOther())) {
            title = c.getSpeciesOther();
        }
        tvTitle.setText(title);
        tvTags.setText(TextUtils.join(", ", c.getConditionTags()));
        tvMeta.setText(context.getString(R.string.case_id_format, c.getCaseId())
                + "  ·  " + context.getString(R.string.urgency_format, c.getUrgency()));

        bindStatusBadge(context, tvStatus, c.getStatus());
        return view;
    }

    /** Shared with PossibleDuplicateActivity so badges look identical. */
    public static void bindStatusBadge(Context context, TextView badge, String status) {
        int label;
        int bg;
        int fg;
        switch (status) {
            case Case.STATUS_ACTIVE:
                label = R.string.status_active;
                bg = R.color.info_soft;
                fg = R.color.info;
                break;
            case Case.STATUS_COMPLETED:
                label = R.string.status_rescued;
                bg = R.color.success_soft;
                fg = R.color.success;
                break;
            case Case.STATUS_CANCELLED:
                label = R.string.status_cancelled;
                bg = R.color.error_soft;
                fg = R.color.error;
                break;
            case Case.STATUS_ANIMAL_NOT_FOUND:
                label = R.string.status_animal_not_found;
                bg = R.color.warning_soft;
                fg = R.color.warning;
                break;
            default:
                label = R.string.status_pending;
                bg = R.color.primary_soft;
                fg = R.color.primary;
                break;
        }
        badge.setText(label);
        badge.setTextColor(ContextCompat.getColor(context, fg));
        GradientDrawable pill = new GradientDrawable();
        pill.setColor(ContextCompat.getColor(context, bg));
        pill.setCornerRadius(badge.getResources().getDimensionPixelSize(R.dimen.badge_radius));
        badge.setBackground(pill);
    }
}
