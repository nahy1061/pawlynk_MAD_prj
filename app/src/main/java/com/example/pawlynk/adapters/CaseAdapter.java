package com.example.pawlynk.adapters;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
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
        TextView tvStatus = view.findViewById(R.id.tv_case_status);
        TextView tvDate = view.findViewById(R.id.tv_case_date);

        tvTitle.setText(buildTitle(c));
        tvDate.setText(formatDate(context, c.getCreatedAt()));
        bindStatusBadge(context, tvStatus, c.getStatus());
        return view;
    }

    /** Mockup-17 title: "Injured Dog - F-7, Islamabad". */
    public static String buildTitle(Case c) {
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

    /** "Today" / "12 Dec" / "28 Nov 2025" depending on age. */
    public static String formatDate(Context context, long timestamp) {
        java.util.Calendar then = java.util.Calendar.getInstance();
        java.util.Calendar today = java.util.Calendar.getInstance();
        then.setTimeInMillis(timestamp);
        if (then.get(java.util.Calendar.YEAR) == today.get(java.util.Calendar.YEAR)
                && then.get(java.util.Calendar.DAY_OF_YEAR)
                == today.get(java.util.Calendar.DAY_OF_YEAR)) {
            return context.getString(R.string.time_today);
        }
        java.text.SimpleDateFormat format;
        if (then.get(java.util.Calendar.YEAR) == today.get(java.util.Calendar.YEAR)) {
            format = new java.text.SimpleDateFormat("d MMM", java.util.Locale.getDefault());
        } else {
            format = new java.text.SimpleDateFormat("d MMM yyyy", java.util.Locale.getDefault());
        }
        return format.format(then.getTime());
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
