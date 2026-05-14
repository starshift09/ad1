package com.example.sportsitemsrecv;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    String[] sportsItems = {
            "Cricket Bat",
            "Football",
            "Tennis Racket",
            "Basketball",
            "Volleyball",
            "Table Tennis Racket",
            "Hockey Stick",
            "Badminton Racquet",
            "Golf Club",
            "Rugby Ball",
            "Snooker Ball",
            "Boxing Gloves",
            "Wrestling Belt",
            "canoe",
            "Cycle",
            "Running Shoes"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView =
                findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        SportsAdapter adapter =
                new SportsAdapter(sportsItems);

        recyclerView.setAdapter(adapter);
    }
}