package com.example.pawlynk.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.pawlynk.R;
import com.example.pawlynk.activities.CaseDetailsActivity;
import com.example.pawlynk.activities.ReportStep1Activity;
import com.example.pawlynk.adapters.CaseAdapter;
import com.example.pawlynk.data.InMemoryCaseStore;
import com.example.pawlynk.models.Case;

import java.util.ArrayList;
import java.util.List;

public class ReportsFragment extends Fragment {

    private final List<Case> cases = new ArrayList<>();
    private CaseAdapter adapter;
    private ListView listView;
    private View emptyState;
    private String email;
    private String role;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_reports, container, false);

        Bundle args = getArguments();
        if (args != null) {
            email = args.getString("email");
            role = args.getString("role");
        }

        listView = view.findViewById(R.id.list_cases);
        emptyState = view.findViewById(R.id.empty_state);
        adapter = new CaseAdapter(requireContext(), cases);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener((parent, v, position, id) -> {
            Case clicked = cases.get(position);
            Intent intent = new Intent(requireActivity(), CaseDetailsActivity.class);
            intent.putExtra("case_id", clicked.getCaseId());
            startActivity(intent);
        });

        Button btnReport = view.findViewById(R.id.btn_report_a_stray);
        btnReport.setOnClickListener(v -> openReportForm());

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        cases.clear();
        cases.addAll(InMemoryCaseStore.getCasesForReporter(email));
        adapter.notifyDataSetChanged();
        boolean isEmpty = cases.isEmpty();
        emptyState.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        listView.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
    }

    private void openReportForm() {
        Intent intent = new Intent(requireActivity(), ReportStep1Activity.class);
        intent.putExtra("email", email);
        intent.putExtra("role", role);
        startActivity(intent);
    }
}
