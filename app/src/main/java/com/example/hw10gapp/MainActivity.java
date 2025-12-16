package com.example.hw10gapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etAge;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String ageStr = etAge.getText().toString().trim();

                if (name.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Введите имя", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (ageStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Введите возраст", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    int age = Integer.parseInt(ageStr);

                    // Переход на второй экран с передачей данных
                    Intent intent = new Intent(MainActivity.this, BirthdayActivity.class);
                    intent.putExtra("name", name);
                    intent.putExtra("age", age);
                    startActivity(intent);

                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Введите корректный возраст", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}