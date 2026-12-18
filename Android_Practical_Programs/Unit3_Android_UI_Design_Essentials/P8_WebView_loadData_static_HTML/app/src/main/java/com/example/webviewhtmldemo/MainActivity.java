package com.example.webviewhtmldemo;

import android.os.Bundle;
import android.webkit.WebView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        WebView webView = findViewById(R.id.webview);

        String html = "<html><body>"
                + "<h1>Hello from loadData()</h1>"
                + "<p>This is <b>static HTML</b> shown inside a WebView.</p>"
                + "</body></html>";

        // loadData(String data, String mimeType, String encoding)
        webView.loadData(html, "text/html", "UTF-8");
    }
}
