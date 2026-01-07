package com.example.mad_assignment3;

// --- ADD THIS IMPORT ---
import android.content.SharedPreferences;

// You will likely need these imports as well for a login activity
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // This line will now work correctly because SharedPreferences is imported
        SharedPreferences pref = getSharedPreferences("app", MODE_PRIVATE);

        // Example usage of SharedPreferences to check if a user is already logged in
        if (pref.getBoolean("isLoggedIn", false)) {
            // If already logged in, go directly to the main activity
            startActivity(new Intent(this, MainActivity.class));
            finish(); // Close the login activity
            return; // Stop further execution of onCreate
        }

        EditText usernameEditText = findViewById(R.id.username);
        EditText passwordEditText = findViewById(R.id.password);
        Button loginButton = findViewById(R.id.login_button);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = usernameEditText.getText().toString();
                String password = passwordEditText.getText().toString();

                // Example login logic
                if (username.equals("admin") && password.equals("password")) {
                    // Save the logged-in state
                    SharedPreferences.Editor editor = pref.edit();
                    editor.putBoolean("isLoggedIn", true);
                    editor.apply();

                    // Navigate to the main activity
                    startActivity(new Intent(LoginActivity.this, MainActivity.class));
                    finish(); // Close the login activity
                } else {
                    Toast.makeText(LoginActivity.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
