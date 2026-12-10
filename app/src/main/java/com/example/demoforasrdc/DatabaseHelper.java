package com.example.demoforasrdc;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "InternASRDC.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_USERS = "users";

    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_MOBILE = "mobile";

    private static final String PREF_NAME = "UserSession";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_LOGGED_IN = "is_logged_in";

    private final Context context;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        this.context = context;
    }

    // Create users table
    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE " + TABLE_USERS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME + " TEXT NOT NULL, " +
                COL_MOBILE + " TEXT NOT NULL UNIQUE)";

        db.execSQL(query);
    }

    // Handle future database upgrades
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // Register a new user
    public long registerUser(String name, String mobile) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_MOBILE, mobile);

        return db.insert(TABLE_USERS, null, values);
    }

    // Check whether mobile number exists
    public boolean checkMobile(String mobile) {
        SQLiteDatabase db = this.getReadableDatabase();

        try (Cursor cursor = db.query(
                TABLE_USERS,
                new String[]{COL_ID},
                COL_MOBILE + "=?",
                new String[]{mobile},
                null, null, null)) {

            return cursor != null && cursor.moveToFirst();
        }
    }

    // Get user ID using mobile number
    public int getUserId(String mobile) {
        SQLiteDatabase db = this.getReadableDatabase();

        try (Cursor cursor = db.query(
                TABLE_USERS,
                new String[]{COL_ID},
                COL_MOBILE + "=?",
                new String[]{mobile},
                null, null, null)) {

            if (cursor != null && cursor.moveToFirst()) {
                return cursor.getInt(0);
            }
        }

        return -1;
    }

    // Save login session
    public void saveSession(int userId) {
        SharedPreferences preferences = getContextPreferences();

        preferences.edit()
                .putInt(KEY_USER_ID, userId)
                .putBoolean(KEY_LOGGED_IN, true)
                .apply();
    }

    // Check whether user is logged in
    public boolean isLoggedIn() {
        return getContextPreferences()
                .getBoolean(KEY_LOGGED_IN, false);
    }

    // Get currently logged-in user ID
    public int getLoggedInUserId() {
        return getContextPreferences()
                .getInt(KEY_USER_ID, -1);
    }

    // Clear login session
    public void logout() {
        getContextPreferences()
                .edit()
                .clear()
                .apply();
    }

    private SharedPreferences getContextPreferences() {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }
}