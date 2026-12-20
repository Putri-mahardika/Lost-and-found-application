package com.mobappdev.lostfoundapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "lostfound.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE = "reports";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "item_name TEXT NOT NULL, "
                + "report_type TEXT NOT NULL, "
                + "description TEXT NOT NULL, "
                + "location TEXT NOT NULL, "
                + "contact TEXT NOT NULL, "
                + "photo BLOB NOT NULL, "
                + "created_at TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public long insertReport(Report report) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("item_name", report.getItemName());
        values.put("report_type", report.getReportType());
        values.put("description", report.getDescription());
        values.put("location", report.getLocation());
        values.put("contact", report.getContact());
        values.put("photo", report.getPhoto());
        values.put("created_at", report.getCreatedAt());
        return db.insert(TABLE, null, values);
    }

    public List<Report> getAllReports() {
        List<Report> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE, null, null, null, null, null, "id DESC");
        while (cursor.moveToNext()) {
            list.add(fromCursor(cursor));
        }
        cursor.close();
        return list;
    }

    public Report getReportById(long id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE, null, "id = ?",
                new String[]{String.valueOf(id)}, null, null, null);
        Report report = null;
        if (cursor.moveToFirst()) {
            report = fromCursor(cursor);
        }
        cursor.close();
        return report;
    }

    private Report fromCursor(Cursor c) {
        Report r = new Report(
                c.getString(c.getColumnIndexOrThrow("item_name")),
                c.getString(c.getColumnIndexOrThrow("report_type")),
                c.getString(c.getColumnIndexOrThrow("description")),
                c.getString(c.getColumnIndexOrThrow("location")),
                c.getString(c.getColumnIndexOrThrow("contact")),
                c.getBlob(c.getColumnIndexOrThrow("photo")),
                c.getString(c.getColumnIndexOrThrow("created_at")));
        r.setId(c.getLong(c.getColumnIndexOrThrow("id")));
        return r;
    }
}