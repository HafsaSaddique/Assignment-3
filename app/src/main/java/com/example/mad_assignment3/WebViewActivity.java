package com.example.mad_assignment3;

// --- ERROR FIX 4: Add all necessary imports ---
import android.os.Bundle;
import android.webkit.WebView; // Import the WebView class
import android.webkit.WebViewClient; // Important for in-app browsing

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// --- ERROR FIX 1: The class must extend AppCompatActivity ---
public class WebViewActivity extends AppCompatActivity {

    // --- ERROR FIX 2: All executable code must be inside a method ---
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // --- ERROR FIX 3: Set the layout file for this activity ---
        // Make sure you have a layout file named 'activity_web_view.xml'
        setContentView(R.layout.activity_web_view);

        // --- Your original logic, now placed correctly inside onCreate() ---
        WebView w = findViewById(R.id.web);

        // Enable JavaScript (good practice)
        w.getSettings().setJavaScriptEnabled(true);

        // **IMPORTANT FIX**: Use a WebViewClient to open links inside your app
        // Without this, links might open in an external browser.
        w.setWebViewClient(new WebViewClient());

        // Load the desired URL
        w.loadUrl("https://jsonplaceholder.typicode.com");
        // --- End of your logic ---


        // Standard code for handling window insets (for edge-to-edge display)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
