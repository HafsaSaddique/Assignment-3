package com.example.mad_assignment3;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // --- THEME SETUP (MUST BE CALLED BEFORE super.onCreate() and setContentView()) ---
        SharedPreferences pref = getSharedPreferences("app", MODE_PRIVATE);
        int theme = pref.getInt("theme", 0);

        if (theme == 1) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }
        // --- END OF THEME SETUP ---

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // --- ERROR FIX 1: The Window Insets Listener must be inside onCreate() ---
        // It should also be attached to the main layout view (e.g., with id 'main')
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize RecyclerView and its adapter with an empty list initially
        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));
        PostAdapter adapter = new PostAdapter(new ArrayList<>());
        rv.setAdapter(adapter);

        // --- ERROR FIX 2: Network operations must be on a background thread ---
        // Use an ExecutorService to run the network code on a different thread
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            // Background work starts here
            DBHelper db = new DBHelper(this);
            ArrayList<Post> posts = new ArrayList<>();
            boolean networkSuccess = false;

            try {
                URL url = new URL("https://jsonplaceholder.typicode.com/posts");
                BufferedReader r = new BufferedReader(new InputStreamReader(url.openStream()));
                JSONArray arr = new JSONArray(r.readLine());

                // It's better to clear old data before inserting new data
                db.clearAll();
                for (int i = 0; i < 10; i++) {
                    JSONObject o = arr.getJSONObject(i);
                    Post p = new Post(o.getInt("id"), o.getString("title"));
                    db.insert(p); // Insert into the database
                    posts.add(p); // Add to our list for immediate display
                }
                networkSuccess = true;
            } catch (Exception e) {
                // Network failed, do nothing here, the 'finally' block will handle it
                e.printStackTrace();
            }

            // This part will run after the background work is done
            final ArrayList<Post> finalPosts;
            if (networkSuccess) {
                finalPosts = posts;
            } else {
                // If the network failed, fetch data from the local database
                finalPosts = db.getAll(); // offline mode
            }

            // UI updates must be on the main thread
            handler.post(() -> {
                adapter.updatePosts(finalPosts);
            });
        });
    }
}
