package com.example.customadapterdemo;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final String[] names = {"Amit", "Bhavna", "Chirag", "Divya", "Esha"};
        final String[] courses = {"B.Pharm", "BCA", "B.Tech", "MBA", "B.Sc"};

        ListView listStudents = findViewById(R.id.listStudents);
        listStudents.setAdapter(new StudentAdapter(this, names, courses));

        listStudents.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(MainActivity.this,
                        names[position] + " - " + courses[position], Toast.LENGTH_SHORT).show();
            }
        });
    }
}
