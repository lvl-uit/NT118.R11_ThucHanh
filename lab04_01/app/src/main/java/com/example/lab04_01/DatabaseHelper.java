package com.example.lab04_01;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "Cau05_06_Database.db";
    private static final int DATABASE_VERSION = 2;

    // Cau 05
    public static final String TABLE_NAME = "tbllop";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_CLASS_CODE = "malop";
    public static final String COLUMN_CLASS_NAME = "tenlop";
    public static final String COLUMN_STUDENT_COUNT = "siso";

    // Cau 06
    public static final String TABLE_USERS = "Users";
    public static final String COL_USER_ID = "id";
    public static final String COL_USER_NAME = "username";
    public static final String COL_USER_PASS = "password";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // Tao bang Cau 05
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_CLASS_CODE + " TEXT UNIQUE, " +
                COLUMN_CLASS_NAME + " TEXT, " +
                COLUMN_STUDENT_COUNT + " INTEGER)";
        db.execSQL(CREATE_TABLE);

        // Tao bang Cau 06
        String CREATE_TABLE_USERS = "CREATE TABLE " + TABLE_USERS + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USER_NAME + " TEXT UNIQUE, " +
                COL_USER_PASS + " TEXT)";
        db.execSQL(CREATE_TABLE_USERS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // Them lop hoc (Cau 05)
    public void insertClass(String code, String name, int count) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CLASS_CODE, code);
        values.put(COLUMN_CLASS_NAME, name);
        values.put(COLUMN_STUDENT_COUNT, count);
        db.insert(TABLE_NAME, null, values);
        db.close();
    }

    // Cap nhat lop hoc theo ma lop (Cau 05)
    public void updateClass(String code, String name, int count) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CLASS_NAME, name);
        values.put(COLUMN_STUDENT_COUNT, count);
        db.update(TABLE_NAME, values, COLUMN_CLASS_CODE + " = ?", new String[]{code});
        db.close();
    }

    // Xoa lop hoc theo ma lop (Cau 05)
    public void deleteClass(String code) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, COLUMN_CLASS_CODE + " = ?", new String[]{code});
        db.close();
    }

    // Lay danh sach lop hoc (Cau 05)
    public Cursor getAllClasses() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT rowid as _id, * FROM " + TABLE_NAME, null);
    }

    // Dang ky tai khoan (Cau 06)
    public boolean registerUser(String username, String md5Password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USER_NAME, username);
        values.put(COL_USER_PASS, md5Password);

        long result = db.insert(TABLE_USERS, null, values);
        db.close();
        return result != -1;
    }

    // Kiem tra thong tin Users (Cau 06)
    public boolean checkUserLogin(String username, String md5Password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_USERS + " WHERE " + COL_USER_NAME + " = ? AND " + COL_USER_PASS + " = ?",
                new String[]{username, md5Password}
        );
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        db.close();
        return exists;
    }
}
