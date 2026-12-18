package com.example.implicitintentdemo;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtUrl, edtLocation, edtShare;
    Button btnWebsite, btnLocation, btnShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtUrl = findViewById(R.id.edtUrl);
        edtLocation = findViewById(R.id.edtLocation);
        edtShare = findViewById(R.id.edtShare);
        btnWebsite = findViewById(R.id.btnWebsite);
        btnLocation = findViewById(R.id.btnLocation);
        btnShare = findViewById(R.id.btnShare);

        // 1. Open a website (ACTION_VIEW + web Uri)
        btnWebsite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = edtUrl.getText().toString().trim();
                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    url = "http://" + url;
                }
                launch(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
            }
        });

        // 2. Open a location in a map app (ACTION_VIEW + geo Uri)
        btnLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String place = edtLocation.getText().toString().trim();
                Uri geo = Uri.parse("geo:0,0?q=" + Uri.encode(place));
                launch(new Intent(Intent.ACTION_VIEW, geo));
            }
        });

        // 3. Share text (ACTION_SEND)
        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("text/plain");
                intent.putExtra(Intent.EXTRA_TEXT, edtShare.getText().toString());
                launch(Intent.createChooser(intent, "Share via"));
            }
        });
    }

    private void launch(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No app found to handle this action", Toast.LENGTH_SHORT).show();
        }
    }
}
