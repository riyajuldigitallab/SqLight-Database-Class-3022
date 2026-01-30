package com.riyajul.sqlightdatabae;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edName,edNumber;
    Button buttonINsert,buttonShow;

    DataBaseHelper dataBaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edName = findViewById(R.id.edName);
        edNumber = findViewById(R.id.edNumber);
        buttonINsert = findViewById(R.id.buttonINsert);
        buttonShow = findViewById(R.id.buttonShow);

        dataBaseHelper = new DataBaseHelper(MainActivity.this);

        buttonINsert.setOnClickListener(v -> {

            String name = edName.getText().toString();
            String mobile = edNumber.getText().toString();
            dataBaseHelper.insertData(name,mobile);


        });

        buttonShow.setOnClickListener(v -> {

            startActivity(new Intent(MainActivity.this,MainActivity2.class));

        });
    }
}