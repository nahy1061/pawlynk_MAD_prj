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

import com.example.pawlynk.MainActivity;
import com.example.pawlynk.R;

public class ProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        TextView tvUserInfo = view.findViewById(R.id.tv_user_info);
        Button btnLogout = view.findViewById(R.id.btn_logout);

        Bundle args = getArguments();
        String email = args != null ? args.getString("email") : null;
        if (email != null && !email.isEmpty()) {
            tvUserInfo.setText(getString(R.string.user_info) + ": " + email);
        }

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(requireActivity(), MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        return view;
    }
}
