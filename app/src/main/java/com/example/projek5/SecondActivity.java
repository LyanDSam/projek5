package com.example.projek5;

import android.content.Intent;
import android.os.Bundle;
import android.renderscript.Sampler;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

public class SecondActivity extends AppCompatActivity {

    String hitung;
    Double hasil;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        TextView TVhitung, TVhasil;
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        TVhitung = findViewById(R.id.hitung);
        TVhasil = findViewById(R.id.hasil);
        Intent intent = getIntent();
        if(intent.hasExtra(MainActivity.EXTRAhitung)){
            hitung = intent.getStringExtra("HITUNG");
            TVhitung.setText(hitung);
        if(intent.hasExtra(MainActivity.EXTRAhasil)){
            hasil = intent.getDoubleExtra("HASIL", 0.0);}
            if(hitung.contains("/")){
                DecimalFormat df = new DecimalFormat("#.##");
                String hasilFORMAT = df.format(hasil);
                TVhasil.setText(String.valueOf(hasilFORMAT));
            } else {
                int hasilInt = hasil.intValue();
                TVhasil.setText(String.valueOf(hasilInt));
            }
        }


    }

    public void back(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}