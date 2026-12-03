package com.example.lab04_00;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "StudentManagement.db";
    private static final int DATABASE_VERSION = 3;

    // Bảng Lớp học (tbllop)
    public static final String TABLE_NAME = "tbllop";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_CLASS_CODE = "malop";
    public static final String COLUMN_CLASS_NAME = "tenlop";
    public static final String COLUMN_STUDENT_COUNT = "siso";

    // Bảng Người dùng (Users)
    public static final String TABLE_USERS = "Users";
    public static final String COLUMN_USER_ID = "id";
    public static final String COLUMN_USERNAME = "username";
    public static final String COLUMN_PASSWORD = "password";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tạo bảng tbllop
        String CREATE_TABLE_LOP = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_CLASS_CODE + " TEXT UNIQUE, " +
                COLUMN_CLASS_NAME + " TEXT, " +
                COLUMN_STUDENT_COUNT + " INTEGER)";
        db.execSQL(CREATE_TABLE_LOP);

        // Tạo bảng Users
        String CREATE_TABLE_USERS = "CREATE TABLE " + TABLE_USERS + " (" +
                COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_USERNAME + " TEXT UNIQUE, " +
                COLUMN_PASSWORD + " TEXT)";
        db.execSQL(CREATE_TABLE_USERS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // HÀM MÃ HÓA MD5
    public static String md5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] messageDigest = md.digest(input.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                String hex = Integer.toHexString(0xFF & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    // CÁC PHƯƠNG THỨC BẢNG USERS
    public boolean registerUser(String username, String rawPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN_PASSWORD, md5(rawPassword)); // Mã hóa MD5 trước khi lưu
        long result = db.insert(TABLE_USERS, null, values);
        db.close();
        return result != -1;
    }

    public boolean checkUserLogin(String username, String rawPassword) {
        SQLiteDatabase db = this.getReadableDatabase();
        String hashedPassword = md5(rawPassword); // Mã hóa MD5 mật khẩu cần kiểm tra
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_USERS + " WHERE " + COLUMN_USERNAME + " = ? AND " + COLUMN_PASSWORD + " = ?",
                new String[]{username, hashedPassword}
        );
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        db.close();
        return exists;
    }

    // CÁC PHƯƠNG THỨC BẢNG TBLLOP
    public void insertClass(String code, String name, int count) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CLASS_CODE, code);
        values.put(COLUMN_CLASS_NAME, name);
        values.put(COLUMN_STUDENT_COUNT, count);
        db.insert(TABLE_NAME, null, values);
        db.close();
    }

    public void updateClass(String code, String name, int count) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CLASS_NAME, name);
        values.put(COLUMN_STUDENT_COUNT, count);
        db.update(TABLE_NAME, values, COLUMN_CLASS_CODE + " = ?", new String[]{code});
        db.close();
    }

    public void deleteClass(String code) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, COLUMN_CLASS_CODE + " = ?", new String[]{code});
        db.close();
    }

    public Cursor getAllClasses() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT rowid as _id, * FROM " + TABLE_NAME, null);
    }


}


