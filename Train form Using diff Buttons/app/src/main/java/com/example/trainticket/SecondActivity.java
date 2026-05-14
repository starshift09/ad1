package com.example.trainticket;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvResult = findViewById(R.id.tvResult);

        String name =
                getIntent().getStringExtra("name");

        String berth =
                getIntent().getStringExtra("berth");

        String city =
                getIntent().getStringExtra("city");

        String meal =
                getIntent().getStringExtra("meal");

        String result =
                "Name: " + name +
                        "\nBerth: " + berth +
                        "\nDestination: " + city +
                        "\nMeal: " + meal;

        tvResult.setText(result);
    }
}