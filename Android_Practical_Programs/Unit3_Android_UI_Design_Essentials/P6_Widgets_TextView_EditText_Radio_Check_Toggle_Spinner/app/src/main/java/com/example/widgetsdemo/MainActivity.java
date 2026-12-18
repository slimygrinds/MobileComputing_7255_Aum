package com.example.widgetsdemo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtName, edtEmail, edtPassword;
    RadioGroup radioGroup;
    CheckBox chkReading, chkMusic, chkTerms;
    ToggleButton toggleButton;
    Spinner spinnerExample;
    Button btnSubmit;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        radioGroup = findViewById(R.id.radioGroup);
        chkReading = findViewById(R.id.chkReading);
        chkMusic = findViewById(R.id.chkMusic);
        chkTerms = findViewById(R.id.chkTerms);
        toggleButton = findViewById(R.id.toggleButton);
        spinnerExample = findViewById(R.id.spinnerExample);
        btnSubmit = findViewById(R.id.btnSubmit);
        txtResult = findViewById(R.id.txtResult);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!chkTerms.isChecked()) {
                    Toast.makeText(MainActivity.this,
                            "Please accept the terms and conditions", Toast.LENGTH_SHORT).show();
                    return;
                }

                String name = edtName.getText().toString();
                String email = edtEmail.getText().toString();

                // RadioButton: find the selected one
                RadioButton selected = findViewById(radioGroup.getCheckedRadioButtonId());
                String gender = selected.getText().toString();

                // CheckBox
                StringBuilder hobbies = new StringBuilder();
                if (chkReading.isChecked()) hobbies.append("Reading ");
                if (chkMusic.isChecked()) hobbies.append("Music ");

                // ToggleButton
                String notify = toggleButton.isChecked() ? "ON" : "OFF";

                // Spinner
                String course = spinnerExample.getSelectedItem().toString();

                txtResult.setText("Name: " + name
                        + "\nEmail: " + email
                        + "\nGender: " + gender
                        + "\nHobbies: " + hobbies
                        + "\nNotifications: " + notify
                        + "\nCourse: " + course);
            }
        });
    }
}
