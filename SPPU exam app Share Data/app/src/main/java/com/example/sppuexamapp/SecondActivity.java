package com.example.sppuexamapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_second);

        tvResult = findViewById(R.id.tvResult);

        String name = getIntent().getStringExtra("student_name");
        String prn = getIntent().getStringExtra("student_prn");
        String branch = getIntent().getStringExtra("student_branch");

        tvResult.setText("Name: " + name + "\nPRN: " + prn + "\nBranch: " + branch);
    }
}