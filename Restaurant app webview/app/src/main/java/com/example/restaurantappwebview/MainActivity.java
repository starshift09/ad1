package com.example.restaurantappwebview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends AppCompatActivity {

    WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webView);

        // Open inside app

        webView.setWebViewClient(new WebViewClient());

        // Enable JavaScript

        webView.getSettings().setJavaScriptEnabled(true);

        // Load Website

        webView.loadUrl("https://www.zomato.com");
    }

}