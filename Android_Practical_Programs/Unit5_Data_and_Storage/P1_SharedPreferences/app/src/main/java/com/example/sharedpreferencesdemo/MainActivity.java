package com.example.sharedpreferencesdemo;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editUsername, editAge;
    private Button btnSave, btnLoad;
    private TextView textViewResult;
    private SharedPreferences sharedPreferences;
    private static final String PREF_NAME = "MyPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editUsername = findViewById(R.id.editUsername);
        editAge = findViewById(R.id.editAge);
        btnSave = findViewById(R.id.btnSave);
        btnLoad = findViewById(R.id.btnLoad);
        textViewResult = findViewById(R.id.textViewResult);

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        // Save Data
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = editUsername.getText().toString();
                String ageText = editAge.getText().toString();

                if (username.isEmpty() || ageText.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter username and age", Toast.LENGTH_SHORT).show();
                    return;
                }
                int age = Integer.parseInt(ageText);

                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("username", username);
                editor.putInt("age", age);
                editor.apply(); // Save changes asynchronously

                textViewResult.setText("Data Saved!");
            }
        });

        // Load Data
        btnLoad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = sharedPreferences.getString("username", "No Name");
                int age = sharedPreferences.getInt("age", 0);

                textViewResult.setText("Username: " + username + "\nAge: " + age);
            }
        });
    }
}
