package com.example.projek5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText bil1;
    EditText bil2;
    double bil1D, bil2D, bil1INT, bil2INT, hasil;
    public static final String EXTRAhasil = "HASIL";
    public static final String EXTRAhitung = "HITUNG";



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
    }

    public void tambah(View view) {
        getDOUBLE();
        hasil = bil1D + bil2D;
        openSecond(bil1D+" + "+bil2D, hasil);

    }

    public void kurang(View view) {
        getDOUBLE();
        hasil = bil1D - bil2D;
        openSecond(bil1D+" - "+bil2D, hasil);

    }

    public void kali(View view) {
        getDOUBLE();
        hasil = bil1D * bil2D;
        openSecond(bil1D+" x "+bil2D, hasil);

    }

    public void bagi(View view) {
        getDOUBLE();
        hasil = bil1D / bil2D;
        openSecond(bil1D+" / "+bil2D, hasil);
    }

    private void openSecond(String hitung, double hasil){
        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra(EXTRAhitung, hitung);
        intent.putExtra(EXTRAhasil, hasil);
        startActivity(intent);
    }

    public void getDOUBLE(){
        bil1 = findViewById(R.id.editBil1);
        bil2 = findViewById(R.id.editBil2);
        bil1D = Double.parseDouble(bil1.getText().toString());
        bil2D = Double.parseDouble(bil2.getText().toString());
    }
}