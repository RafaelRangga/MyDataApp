package com.example.mydataapp; // Pastikan package ini sesuai dengan punyamu

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "MyDataApp.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "mahasiswa";

    // Nama-nama Kolom
    private static final String COL_ID = "id";
    private static final String COL_NIM = "nim";
    private static final String COL_NAMA = "nama";
    private static final String COL_PRODI = "prodi";
    private static final String COL_KELAS = "kelas";
    private static final String COL_ALAMAT = "alamat";
    private static final String COL_EMAIL = "email";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NIM + " TEXT, " +
                COL_NAMA + " TEXT, " +
                COL_PRODI + " TEXT, " +
                COL_KELAS + " TEXT, " +
                COL_ALAMAT + " TEXT, " +
                COL_EMAIL + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Fungsi untuk menambah data
    public boolean insertData(String nim, String nama, String prodi, String kelas, String alamat, String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_NIM, nim);
        contentValues.put(COL_NAMA, nama);
        contentValues.put(COL_PRODI, prodi);
        contentValues.put(COL_KELAS, kelas);
        contentValues.put(COL_ALAMAT, alamat);
        contentValues.put(COL_EMAIL, email);

        long result = db.insert(TABLE_NAME, null, contentValues);
        return result != -1; // Jika -1 berarti gagal, selain itu berhasil
    }

    // Fungsi untuk mengambil semua data agar bisa ditampilkan di ListView
    public ArrayList<String> getAllData() {
        ArrayList<String> dataList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor.moveToFirst()) {
            do {
                String data = "NIM: " + cursor.getString(1) + "\n" +
                        "Nama: " + cursor.getString(2) + "\n" +
                        "Prodi: " + cursor.getString(3) + "\n" +
                        "Kelas: " + cursor.getString(4) + "\n" +
                        "Alamat: " + cursor.getString(5) + "\n" +
                        "Email: " + cursor.getString(6);
                dataList.add(data);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return dataList;
    }
}