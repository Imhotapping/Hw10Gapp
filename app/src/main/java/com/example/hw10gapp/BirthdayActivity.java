package com.example.hw10gapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BirthdayActivity extends AppCompatActivity {

    private TextView tvCongratulation, tvAge;
    private ImageView ivBirthdayCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_birthday);

        tvCongratulation = findViewById(R.id.tvCongratulation);
        tvAge = findViewById(R.id.tvAge);

        String name = getIntent().getStringExtra("name");
        int age = getIntent().getIntExtra("age", 0);

        String congratulationText = "С днем рождения, " + name + "!";
        tvCongratulation.setText(congratulationText);

        String ageText = "Ваш возраст: " + age;
        tvAge.setText(ageText);
    }
}