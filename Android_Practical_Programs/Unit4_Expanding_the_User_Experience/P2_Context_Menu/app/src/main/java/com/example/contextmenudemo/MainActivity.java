package com.example.contextmenudemo;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);
        // 1. Register the view for the context menu
        registerForContextMenu(textView);
    }

    // 2. Inflate the context menu
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Choose a filter");
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    // 3. Handle item selection
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.red) {
            textView.setBackgroundColor(Color.RED);
        } else if (id == R.id.green) {
            textView.setBackgroundColor(Color.GREEN);
        } else if (id == R.id.blue) {
            textView.setBackgroundColor(Color.BLUE);
        } else if (id == R.id.clear) {
            textView.setBackgroundColor(Color.parseColor("#EEEEEE"));
        } else {
            return super.onContextItemSelected(item);
        }
        Toast.makeText(this, item.getTitle() + " Selected", Toast.LENGTH_SHORT).show();
        return true;
    }
}
