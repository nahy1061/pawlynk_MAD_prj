package com.example.pawlynk.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.pawlynk.R;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TextView tvGreeting = view.findViewById(R.id.tv_greeting);
        Bundle args = getArguments();
        String email = args != null ? args.getString("email") : null;
        if (email != null && !email.isEmpty()) {
            tvGreeting.setText(getString(R.string.home_greeting) + ", " + email);
        }

        return view;
    }
}
