package com.example.sqliteapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    // Common Database properties
    private static final String DATABASE_NAME = "Userdata.db";
    private static final int DATABASE_VERSION = 1;

    // UserDetails Table
    private static final String TABLE_USER_DETAILS = "UserDetails";
    private static final String USER_COL_NAME = "name";
    private static final String USER_COL_CONTACT = "contact";
    private static final String USER_COL_DOB = "dob";

    // StudentDetails Table
    private static final String TABLE_STUDENT_DETAILS = "StudentDetails";
    private static final String STUDENT_COL_ID = "idNumber";
    private static final String STUDENT_COL_COURSE = "course";
    private static final String STUDENT_COL_YEAR = "completionYear";


    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase DB) {
        // Create UserDetails table
        DB.execSQL("CREATE TABLE " + TABLE_USER_DETAILS + "(" +
                USER_COL_NAME + " TEXT PRIMARY KEY, " +
                USER_COL_CONTACT + " TEXT, " +
                USER_COL_DOB + " TEXT)");

        // Create StudentDetails table
        DB.execSQL("CREATE TABLE " + TABLE_STUDENT_DETAILS + "(" +
                STUDENT_COL_ID + " TEXT PRIMARY KEY, " +
                STUDENT_COL_COURSE + " TEXT, " +
                STUDENT_COL_YEAR + " TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase DB, int oldVersion, int newVersion) {
        // Drop older tables if they exist
        DB.execSQL("DROP TABLE IF EXISTS " + TABLE_USER_DETAILS);
        DB.execSQL("DROP TABLE IF EXISTS " + TABLE_STUDENT_DETAILS);
        onCreate(DB); // Create tables again
    }

    // --- Methods for UserDetails Table ---

    public Boolean insertuserdata(String name, String contact, String dob) {
        SQLiteDatabase DB = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(USER_COL_NAME, name);
        contentValues.put(USER_COL_CONTACT, contact);
        contentValues.put(USER_COL_DOB, dob);
        long result = DB.insert(TABLE_USER_DETAILS, null, contentValues);
        return result != -1; // returns true if insert is successful
    }

    public Boolean updateuserdata(String name, String contact, String dob) {
        SQLiteDatabase DB = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(USER_COL_CONTACT, contact);
        contentValues.put(USER_COL_DOB, dob);
        Cursor cursor = DB.rawQuery("SELECT * FROM " + TABLE_USER_DETAILS + " WHERE " + USER_COL_NAME + " = ?", new String[]{name});
        if (cursor.getCount() > 0) {
            long result = DB.update(TABLE_USER_DETAILS, contentValues, USER_COL_NAME + "=?", new String[]{name});
            cursor.close();
            return result != -1;
        }
        cursor.close();
        return false;
    }

    public Boolean deletedata(String name) {
        SQLiteDatabase DB = this.getWritableDatabase();
        Cursor cursor = DB.rawQuery("SELECT * FROM " + TABLE_USER_DETAILS + " WHERE " + USER_COL_NAME + " = ?", new String[]{name});
        if (cursor.getCount() > 0) {
            long result = DB.delete(TABLE_USER_DETAILS, USER_COL_NAME + "=?", new String[]{name});
            cursor.close();
            return result != -1;
        }
        cursor.close();
        return false;
    }

    public Cursor getdata() {
        SQLiteDatabase DB = this.getWritableDatabase();
        return DB.rawQuery("SELECT * FROM " + TABLE_USER_DETAILS, null);
    }


    // --- Methods for StudentDetails Table ---

    public Boolean insertStudentData(String idNumber, String course, String completionYear) {
        SQLiteDatabase DB = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(STUDENT_COL_ID, idNumber);
        contentValues.put(STUDENT_COL_COURSE, course);
        contentValues.put(STUDENT_COL_YEAR, completionYear);
        long result = DB.insert(TABLE_STUDENT_DETAILS, null, contentValues);
        return result != -1;
    }

    public Cursor getAllStudentData() {
        SQLiteDatabase DB = this.getWritableDatabase();
        return DB.rawQuery("SELECT * FROM " + TABLE_STUDENT_DETAILS, null);
    }
}
