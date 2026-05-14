package com.example.sppuadmissionapp;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnCourses, btnDialog;

    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCourses = findViewById(R.id.btnCourses);

        btnDialog = findViewById(R.id.btnDialog);

        tvResult = findViewById(R.id.tvResult);

        // Popup Menu

        btnCourses.setOnClickListener(v -> {

            PopupMenu popupMenu =
                    new PopupMenu(
                            MainActivity.this,
                            btnCourses
                    );

            popupMenu.getMenuInflater()
                    .inflate(
                            R.menu.popup_menu,
                            popupMenu.getMenu()
                    );

            popupMenu.setOnMenuItemClickListener(item -> {

                tvResult.setText(
                        "Selected Course:\n"
                                + item.getTitle()
                );

                return true;
            });

            popupMenu.show();
        });

        // Dialog Box

        btnDialog.setOnClickListener(v -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(
                            MainActivity.this
                    );

            builder.setTitle("Admission");

            builder.setMessage(
                    "Admission Submitted Successfully!"
            );

            builder.setPositiveButton(
                    "OK",
                    (dialog, which) -> dialog.dismiss()
            );

            builder.show();
        });
    }

    // Option Menu

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(
                R.menu.option_menu,
                menu
        );

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(
            @NonNull MenuItem item) {

        if (item.getItemId() == R.id.menuAbout) {

            tvResult.setText(
                    "SPPU Admission App"
            );
        }

        else if (item.getItemId() == R.id.menuExit) {

            finish();
        }

        return true;
    }
}