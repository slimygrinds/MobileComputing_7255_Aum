package com.example.mdcdemo;

import android.os.Bundle;
import android.util.Patterns;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final TextInputLayout emailLayout = findViewById(R.id.emailLayout);
        final TextInputEditText edtEmail = findViewById(R.id.edtEmail);
        MaterialButton btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = edtEmail.getText() == null ? "" : edtEmail.getText().toString().trim();

                if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    emailLayout.setError("Enter a valid email address");   // error handling
                } else {
                    emailLayout.setError(null);
                    new MaterialAlertDialogBuilder(MainActivity.this)
                            .setTitle("Success")
                            .setMessage("Email accepted: " + email)
                            .setPositiveButton("OK", null)
                            .show();
                }
            }
        });
    }
}
