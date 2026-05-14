package com.example.trainticket;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName;

    Spinner spinnerBerth;

    RadioButton rbMumbai, rbDelhi, rbNagpur;

    CheckBox cbVeg, cbNonVeg;

    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);

        spinnerBerth = findViewById(R.id.spinnerBerth);

        rbMumbai = findViewById(R.id.rbMumbai);
        rbDelhi = findViewById(R.id.rbDelhi);
        rbNagpur = findViewById(R.id.rbNagpur);

        cbVeg = findViewById(R.id.cbVeg);
        cbNonVeg = findViewById(R.id.cbNonVeg);

        btnSubmit = findViewById(R.id.btnSubmit);

        // Spinner Data

        String[] berth = {
                "Lower Berth",
                "Middle Berth",
                "Upper Berth"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        berth
                );

        spinnerBerth.setAdapter(adapter);

        // Button Click

        btnSubmit.setOnClickListener(v -> {

            String name =
                    etName.getText().toString();

            String berthChoice =
                    spinnerBerth.getSelectedItem().toString();

            String city = "";

            if (rbMumbai.isChecked()) {
                city = "Mumbai";
            }
            else if (rbDelhi.isChecked()) {
                city = "Delhi";
            }
            else if (rbNagpur.isChecked()) {
                city = "Nagpur";
            }

            String meal = "";

            if (cbVeg.isChecked()) {
                meal += "Veg ";
            }

            if (cbNonVeg.isChecked()) {
                meal += "Non-Veg ";
            }

            // Intent

            Intent i = new Intent(
                    MainActivity.this,
                    SecondActivity.class
            );

            // Send Data

            i.putExtra("name", name);
            i.putExtra("berth", berthChoice);
            i.putExtra("city", city);
            i.putExtra("meal", meal);

            startActivity(i);

        });
    }
}