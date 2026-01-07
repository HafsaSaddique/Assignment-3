package com.example.mad_assignment3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    // Define table and column names as constants for best practice
    private static final String DATABASE_NAME = "PostsDB";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_POSTS = "posts";
    private static final String KEY_ID = "id";
    private static final String KEY_TITLE = "title";

    // This is the constructor that was causing the error due to misplaced braces
    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // This method is called when the database is created for the first time.
    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_POSTS_TABLE = "CREATE TABLE " + TABLE_POSTS + "("
                + KEY_ID + " INTEGER PRIMARY KEY,"
                + KEY_TITLE + " TEXT" + ")";
        db.execSQL(CREATE_POSTS_TABLE);
    }

    // This method is called when the database needs to be upgraded.
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop older table if it existed
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_POSTS);
        // Create tables again
        onCreate(db);
    }

    // Method to add a new post
    public void insert(Post post) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_ID, post.id);
        values.put(KEY_TITLE, post.title);

        // Inserting Row
        db.insert(TABLE_POSTS, null, values);
        db.close(); // Closing database connection
    }

    // Method to get all posts from the database
    public ArrayList<Post> getAll() {
        ArrayList<Post> postList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_POSTS;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        // Looping through all rows and adding to list
        if (cursor.moveToFirst()) {
            do {
                Post post = new Post(
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_TITLE))
                );
                postList.add(post);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return postList;
    } // <- NO closing brace here

    // Method to delete all posts
    public void clearAll() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_POSTS, null, null);
        db.close();
    } // <- NO closing brace here

} // <- This is the one and only final closing brace for the DBHelper class
