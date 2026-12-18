package com.example.explicitintentdemo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView txtName = findViewById(R.id.txtName);
        TextView txtEmail = findViewById(R.id.txtEmail);
        Button btnBack = findViewById(R.id.btnBack);

        // Receive the data sent by MainActivity
        String name = getIntent().getStringExtra("NAME");
        String email = getIntent().getStringExtra("EMAIL");

        txtName.setText("Welcome, " + name);
        txtEmail.setText("Email: " + email);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
