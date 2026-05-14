package com.example.sppuexamapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etPRN, etBranch;
    Button btnShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etPRN = findViewById(R.id.etPRN);
        etBranch = findViewById(R.id.etBranch);

        btnShare = findViewById(R.id.btnShare);

        btnShare.setOnClickListener(v -> {

            String name = etName.getText().toString();
            String prn = etPRN.getText().toString();
            String branch = etBranch.getText().toString();

            String data =
                    "Student Name: " + name +
                            "\nPRN: " + prn +
                            "\nBranch: " + branch;

            Intent i = new Intent(Intent.ACTION_SEND);

            i.setType("text/plain");

            i.putExtra(Intent.EXTRA_TEXT, data);

            startActivity(
                    Intent.createChooser(i, "Share via")
            );

        });
    }
}