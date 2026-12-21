package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.example.pawlynk.MainActivity;
import com.example.pawlynk.R;
import com.example.pawlynk.fragments.ActivityFragment;
import com.example.pawlynk.fragments.FeedFragment;
import com.example.pawlynk.fragments.HomeFragment;
import com.example.pawlynk.fragments.MyCasesFragment;
import com.example.pawlynk.fragments.ProfileFragment;
import com.example.pawlynk.fragments.ReportsFragment;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

public class HomeActivity extends AppCompatActivity {

    private String email;
    private String role;
    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        email = getIntent().getStringExtra("email");
        role = getIntent().getStringExtra("role");
        boolean isRescuer = "Rescuer".equals(role);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.getMenu().clear();
        bottomNav.inflateMenu(isRescuer ? R.menu.bottom_nav_rescuer : R.menu.bottom_nav_reporter);

        setupDrawer();

        bottomNav.setOnItemSelectedListener(item -> {
            getSupportFragmentManager()
                    .popBackStackImmediate(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);
            Fragment selected;
            int id = item.getItemId();
            if (id == R.id.nav_reports) {
                selected = reportsFragment();
            } else if (id == R.id.nav_activity) {
                selected = new ActivityFragment();
            } else if (id == R.id.nav_feed) {
                selected = new FeedFragment();
            } else if (id == R.id.nav_my_cases) {
                selected = new MyCasesFragment();
            } else {
                selected = homeFragment();
            }
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, selected)
                    .commit();
            return true;
        });

        if (savedInstanceState == null) {
            String openTab = getIntent().getStringExtra("openTab");
            if ("reports".equals(openTab)) {
                bottomNav.setSelectedItemId(R.id.nav_reports);
            } else if ("mycases".equals(openTab)) {
                bottomNav.setSelectedItemId(R.id.nav_my_cases);
            } else {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, homeFragment())
                        .commit();
            }
        }
    }

    private void setupDrawer() {
        drawerLayout = findViewById(R.id.drawer_layout);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        // Chat entry (mockup top bar; chunk 5 rebuilds the full bar).
        toolbar.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.menu_chats) {
                Intent intent = new Intent(HomeActivity.this, ChatsActivity.class);
                intent.putExtra("email", email);
                intent.putExtra("role", role);
                startActivity(intent);
                return true;
            }
            return false;
        });
        android.graphics.drawable.Drawable chatsIcon =
                toolbar.getMenu().findItem(R.id.menu_chats).getIcon();
        if (chatsIcon != null) {
            chatsIcon.mutate().setTint(androidx.core.content.ContextCompat.getColor(
                    this, R.color.primary));
        }

        NavigationView navView = findViewById(R.id.nav_view);
        View header = navView.getHeaderView(0);
        TextView tvHeaderEmail = header.findViewById(R.id.tv_header_email);
        TextView tvHeaderRole = header.findViewById(R.id.tv_header_role);
        tvHeaderEmail.setText(email != null ? email : "");
        tvHeaderRole.setText("Rescuer".equals(role)
                ? getString(R.string.role_rescuer) : getString(R.string.role_reporter));

        navView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.drawer_profile) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, profileFragment())
                        .addToBackStack(null)
                        .commit();
            } else if (id == R.id.drawer_settings) {
                Toast.makeText(this, R.string.coming_soon, Toast.LENGTH_SHORT).show();
            } else if (id == R.id.drawer_logout) {
                Intent intent = new Intent(HomeActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });
    }

    private HomeFragment homeFragment() {
        HomeFragment fragment = new HomeFragment();
        fragment.setArguments(userArgs());
        return fragment;
    }

    private ReportsFragment reportsFragment() {
        ReportsFragment fragment = new ReportsFragment();
        fragment.setArguments(userArgs());
        return fragment;
    }

    private ProfileFragment profileFragment() {
        ProfileFragment fragment = new ProfileFragment();
        fragment.setArguments(userArgs());
        return fragment;
    }

    private Bundle userArgs() {
        Bundle args = new Bundle();
        args.putString("email", email);
        args.putString("role", role);
        return args;
    }
}
