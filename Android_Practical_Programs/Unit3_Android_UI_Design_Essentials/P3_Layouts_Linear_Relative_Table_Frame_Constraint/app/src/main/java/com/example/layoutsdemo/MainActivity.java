package com.example.layoutsdemo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        open(R.id.btnLinear, LinearActivity.class);
        open(R.id.btnRelative, RelativeActivity.class);
        open(R.id.btnTable, TableActivity.class);
        open(R.id.btnFrame, FrameActivity.class);
        open(R.id.btnConstraint, ConstraintActivity.class);
    }

    private void open(int buttonId, final Class<?> target) {
        Button b = findViewById(buttonId);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, target));
            }
        });
    }
}
