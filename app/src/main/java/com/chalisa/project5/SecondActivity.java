package com.chalisa.project5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {
    private TextView textHitung, textHasil;
    String hitung;
    String hasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        textHitung = findViewById(R.id.textHitung);
        textHasil = findViewById(R.id.textHasil);

        Intent intent = getIntent();
        if (intent.hasExtra(MainActivity.EXTRA_HITUNG)) {
            hitung = intent.getStringExtra(MainActivity.EXTRA_HITUNG);
            textHitung.setText(hitung + "=");
        }
        if (intent.hasExtra(MainActivity.EXTRA_HASIL)) {
            double hasil = intent.getDoubleExtra(MainActivity.EXTRA_HASIL, 0);
            if(hitung.contains("/")) {
                textHasil.setText(hasil + "");
            } else {
                textHasil.setText((int) hasil + "");
            }
        }
    }
}