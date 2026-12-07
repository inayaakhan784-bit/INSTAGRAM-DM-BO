package com.botmaster.ai;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.HttpAuthHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.view.Gravity;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.text.InputType;
import android.graphics.Color;

public class MainActivity extends Activity {
    private static final String DEFAULT_URL = "https://instagram-dm-boy-1.onrender.com/admin";
    private WebView webView;
    private String adminPassword = "";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        showLogin();
    }

    private void showLogin() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(44, 55, 44, 40);
        box.setGravity(Gravity.CENTER_VERTICAL);
        box.setBackgroundColor(Color.rgb(13, 18, 32));

        TextView title = new TextView(this);
        title.setText("BotMaster AI");
        title.setTextColor(Color.WHITE);
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);
        box.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Render admin panel se connect karein");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 12, 0, 24);
        box.addView(subtitle);

        EditText url = new EditText(this);
        url.setSingleLine(true);
        url.setText(DEFAULT_URL);
        url.setHint("https://your-service.onrender.com/admin");
        url.setTextColor(Color.WHITE);
        url.setHintTextColor(Color.GRAY);
        box.addView(url);

        EditText password = new EditText(this);
        password.setSingleLine(true);
        password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        password.setHint("Render ADMIN_PASSWORD");
        password.setTextColor(Color.WHITE);
        password.setHintTextColor(Color.GRAY);
        box.addView(password);

        TextView connect = new TextView(this);
        connect.setText("CONNECT");
        connect.setTextColor(Color.WHITE);
        connect.setTextSize(16);
        connect.setGravity(Gravity.CENTER);
        connect.setPadding(20, 22, 20, 22);
        connect.setBackgroundColor(Color.rgb(65, 105, 225));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.topMargin = 26;
        box.addView(connect, params);

        connect.setOnClickListener(v -> {
            String address = url.getText().toString().trim();
            if (!address.startsWith("https://")) {
                url.setError("HTTPS URL use karein");
                return;
            }
            adminPassword = password.getText().toString();
            if (adminPassword.isEmpty()) {
                password.setError("ADMIN_PASSWORD enter karein");
                return;
            }
            loadPanel(address);
        });
        setContentView(box);
    }

    private void loadPanel(String address) {
        webView = new WebView(this);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return !request.getUrl().getScheme().equals("https");
            }
            @Override public void onReceivedHttpAuthRequest(WebView view, HttpAuthHandler handler, String host, String realm) {
                handler.proceed("admin", adminPassword);
            }
        });
        setContentView(webView);
        webView.loadUrl(address);
    }

    @Override public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }
}
