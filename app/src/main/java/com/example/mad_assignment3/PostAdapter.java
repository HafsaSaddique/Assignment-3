package com.example.mad_assignment3;

// --- ERROR FIX 1: Add all necessary imports ---
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

// The class name 'Holder' is already defined inside this class.
// You should use PostAdapter.Holder as the generic type.
public class PostAdapter extends RecyclerView.Adapter<PostAdapter.Holder> {

    // --- ERROR FIX 2: Use a consistent variable name ---
    // Changed 'list' to 'posts' for clarity, or you could change 'posts' in updatePosts to 'list'.
    // Let's stick with 'list' as it's used elsewhere.
    ArrayList<Post> list;

    public PostAdapter(ArrayList<Post> list) {
        this.list = list;
    }

    // The ViewHolder class is static so it doesn't hold an implicit reference to the outer class.
    static class Holder extends RecyclerView.ViewHolder {
        TextView t;
        Holder(View v) {
            super(v);
            t = v.findViewById(R.id.txtTitle);
        }
    }

    // Use @NonNull annotation for better code quality and to avoid warnings.
    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the layout for a single row
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_post, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        // Set the text for the TextView in the row
        holder.t.setText(list.get(position).title);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    // --- ERROR FIX 2 (continued): Use the correct variable 'list' ---
    public void updatePosts(ArrayList<Post> newPosts) {
        // Clear the existing list
        this.list.clear();
        // Add all the new posts
        this.list.addAll(newPosts);
        // Notify the adapter that the data has changed so it can refresh the UI
        notifyDataSetChanged();
    }
}
