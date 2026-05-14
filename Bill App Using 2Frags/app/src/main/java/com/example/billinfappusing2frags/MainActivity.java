package com.example.billinfappusing2frags;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity {

    Button btnMobile, btnElectricity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnMobile = findViewById(R.id.btnMob);
        btnElectricity = findViewById(R.id.btnElec);

        btnMobile.setOnClickListener(v -> {
            loadFragment(new MobileBilling());
        });

        btnElectricity.setOnClickListener(v -> {
            loadFragment(new ElectricityBilling());
        });
    }

    private void loadFragment(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragContainer, fragment)
                .commit();
    }
}