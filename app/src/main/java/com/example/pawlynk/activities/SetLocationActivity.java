package com.example.pawlynk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pawlynk.R;

import java.util.LinkedHashMap;
import java.util.Map;

public class SetLocationActivity extends AppCompatActivity {

    private String selectedCity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_set_location);

        ImageView imgBack = findViewById(R.id.img_back);
        Button btnCurrentLocation = findViewById(R.id.btn_current_location);
        Button btnContinue = findViewById(R.id.btn_continue);

        Map<String, TextView> chips = new LinkedHashMap<>();
        chips.put(getString(R.string.city_islamabad), findViewById(R.id.chip_islamabad));
        chips.put(getString(R.string.city_rawalpindi), findViewById(R.id.chip_rawalpindi));
        chips.put(getString(R.string.city_lahore), findViewById(R.id.chip_lahore));
        chips.put(getString(R.string.city_karachi), findViewById(R.id.chip_karachi));

        selectedCity = getString(R.string.city_islamabad);

        for (Map.Entry<String, TextView> entry : chips.entrySet()) {
            entry.getValue().setOnClickListener(v -> {
                selectedCity = entry.getKey();
                for (Map.Entry<String, TextView> other : chips.entrySet()) {
                    other.getValue().setBackgroundResource(other.getKey().equals(selectedCity)
                            ? R.drawable.bg_city_chip_selected
                            : R.drawable.bg_city_chip_normal);
                }
            });
        }

        imgBack.setOnClickListener(v -> finish());

        btnCurrentLocation.setOnClickListener(v -> {
            selectedCity = getString(R.string.city_islamabad);
            for (Map.Entry<String, TextView> entry : chips.entrySet()) {
                entry.getValue().setBackgroundResource(entry.getKey().equals(selectedCity)
                        ? R.drawable.bg_city_chip_selected
                        : R.drawable.bg_city_chip_normal);
            }
            Toast.makeText(this,
                    getString(R.string.location_demo_set, selectedCity), Toast.LENGTH_SHORT).show();
        });

        btnContinue.setOnClickListener(v -> {
            String role = getIntent().getStringExtra("role");
            Intent intent;
            if ("Rescuer".equals(role)) {
                intent = new Intent(this, RescuerLevelsActivity.class);
            } else {
                intent = new Intent(this, HomeActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            }
            intent.putExtras(getIntent());
            intent.putExtra("city", selectedCity);
            startActivity(intent);
        });
    }
}
