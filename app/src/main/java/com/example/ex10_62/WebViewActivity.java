package com.example.ex10_62;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;

public class WebViewActivity extends AppCompatActivity {
    WebView webViewNews;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_view);
        webViewNews = findViewById(R.id.webViewNews);
        String url = getIntent().getStringExtra("url");
        webViewNews.getSettings().setJavaScriptEnabled(true);
        webViewNews.setWebViewClient(new WebViewClient());
        webViewNews.loadUrl(url);
    }
}
