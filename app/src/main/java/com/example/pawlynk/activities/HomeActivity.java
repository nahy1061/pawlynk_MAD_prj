package com.example.pawlynk.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.pawlynk.R;
import com.example.pawlynk.fragments.FeedFragment;
import com.example.pawlynk.fragments.HomeFragment;
import com.example.pawlynk.fragments.ProfileFragment;
import com.example.pawlynk.fragments.ReportFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {

    private String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        email = getIntent().getStringExtra("email");

        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, homeFragment())
                    .commit();
        }

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selected;
            int id = item.getItemId();
            if (id == R.id.nav_report) {
                selected = new ReportFragment();
            } else if (id == R.id.nav_feed) {
                selected = new FeedFragment();
            } else if (id == R.id.nav_profile) {
                selected = profileFragment();
            } else {
                selected = homeFragment();
            }
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, selected)
                    .commit();
            return true;
        });
    }

    private HomeFragment homeFragment() {
        HomeFragment fragment = new HomeFragment();
        fragment.setArguments(emailArgs());
        return fragment;
    }

    private ProfileFragment profileFragment() {
        ProfileFragment fragment = new ProfileFragment();
        fragment.setArguments(emailArgs());
        return fragment;
    }

    private Bundle emailArgs() {
        Bundle args = new Bundle();
        args.putString("email", email);
        return args;
    }
}
