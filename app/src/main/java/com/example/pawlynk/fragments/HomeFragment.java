package com.example.pawlynk.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.pawlynk.R;
import com.example.pawlynk.activities.ReportStep1Activity;
import com.example.pawlynk.data.InMemoryCaseStore;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TextView tvGreeting = view.findViewById(R.id.tv_greeting);
        TextView tvStats = view.findViewById(R.id.tv_home_stats);
        Button btnReport = view.findViewById(R.id.btn_home_report);

        Bundle args = getArguments();
        String email = args != null ? args.getString("email") : null;
        String role = args != null ? args.getString("role") : null;
        if (email != null && !email.isEmpty()) {
            tvGreeting.setText(getString(R.string.home_greeting) + ", " + email);
        }

        int reported = InMemoryCaseStore.countReportedBy(email);
        int rescued = InMemoryCaseStore.countRescuedBy(email);
        tvStats.setText(getString(R.string.home_stats_format, reported, rescued));

        btnReport.setOnClickListener(v -> {
            Intent intent = new Intent(requireActivity(), ReportStep1Activity.class);
            intent.putExtra("email", email);
            intent.putExtra("role", role);
            startActivity(intent);
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        View view = getView();
        if (view != null) {
            TextView tvStats = view.findViewById(R.id.tv_home_stats);
            if (tvStats != null) {
                Bundle args = getArguments();
                String email = args != null ? args.getString("email") : null;
                int reported = InMemoryCaseStore.countReportedBy(email);
                int rescued = InMemoryCaseStore.countRescuedBy(email);
                tvStats.setText(getString(R.string.home_stats_format, reported, rescued));
            }
        }
    }
}
