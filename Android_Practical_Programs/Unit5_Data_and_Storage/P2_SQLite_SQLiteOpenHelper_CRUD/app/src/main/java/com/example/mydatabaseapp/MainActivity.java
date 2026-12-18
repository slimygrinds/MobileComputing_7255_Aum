package com.example.mydatabaseapp;

import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtId, edtName, edtEmail;
    Button btnInsert, btnView, btnUpdate, btnDelete;
    TextView txtResult;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtId = findViewById(R.id.edtId);
        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        btnInsert = findViewById(R.id.btnInsert);
        btnView = findViewById(R.id.btnView);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        txtResult = findViewById(R.id.txtResult);

        dbHelper = new DatabaseHelper(this);

        // Insert
        btnInsert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = edtName.getText().toString().trim();
                String email = edtEmail.getText().toString().trim();
                if (name.isEmpty() || email.isEmpty()) {
                    toast("Enter name and email");
                    return;
                }
                dbHelper.insertUser(name, email);
                toast("User inserted");
                clearFields();
                showUsers();
            }
        });

        // View all
        btnView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showUsers();
            }
        });

        // Update
        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idText = edtId.getText().toString().trim();
                if (idText.isEmpty()) {
                    toast("Enter the ID to update");
                    return;
                }
                dbHelper.updateUser(Integer.parseInt(idText),
                        edtName.getText().toString().trim(),
                        edtEmail.getText().toString().trim());
                toast("User updated");
                clearFields();
                showUsers();
            }
        });

        // Delete
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idText = edtId.getText().toString().trim();
                if (idText.isEmpty()) {
                    toast("Enter the ID to delete");
                    return;
                }
                dbHelper.deleteUser(Integer.parseInt(idText));
                toast("User deleted");
                clearFields();
                showUsers();
            }
        });

        showUsers();
    }

    // Fetch all users with a Cursor
    private void showUsers() {
        Cursor cursor = dbHelper.getUsers();
        StringBuilder sb = new StringBuilder();

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                String email = cursor.getString(2);
                Log.d("UserData", "ID: " + id + ", Name: " + name + ", Email: " + email);
                sb.append("ID: ").append(id)
                        .append("\nName: ").append(name)
                        .append("\nEmail: ").append(email)
                        .append("\n\n");
            } while (cursor.moveToNext());
        } else {
            sb.append("No records found");
        }
        cursor.close();
        txtResult.setText(sb.toString());
    }

    private void clearFields() {
        edtId.setText("");
        edtName.setText("");
        edtEmail.setText("");
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
