package com.example.app01.Repositories;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.Nullable;

import com.example.app01.Database.SqliteDbHelper;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CategoryRepository extends SqliteDbHelper {

    public CategoryRepository(@Nullable Context context) {
        super(context);
    }

    private String getCurrentDate() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyy-MM-dd HH:mm:ss");
        ZonedDateTime zone = ZonedDateTime.now();
        return dtf.format(zone);
    }

    // Lưu category mới vào SQLite
    public long saveNewCategory(String nameCate, String description) {
        String currentDate = getCurrentDate();
        ContentValues values = new ContentValues();
        values.put(CATEGORY_NAME, nameCate);
        values.put(CATEGORY_DESC, description);
        values.put(CREATED_AT, currentDate);
        SQLiteDatabase db = this.getWritableDatabase();
        long insert = db.insert(TABLE_CATEGORY, null, values);
        db.close();
        return insert;
    }

    // Lấy toàn bộ danh sách category từ SQLite
    public List<String[]> getAllCategories() {
        List<String[]> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                TABLE_CATEGORY,
                new String[]{CATEGORY_ID, CATEGORY_NAME, CATEGORY_DESC},
                null, null, null, null,
                CREATED_AT + " DESC"
        );
        if (cursor != null && cursor.moveToFirst()) {
            do {
                String[] row = {
                    cursor.getString(0), // id
                    cursor.getString(1), // name
                    cursor.getString(2)  // description
                };
                list.add(row);
            } while (cursor.moveToNext());
            cursor.close();
        }
        db.close();
        return list;
    }
}
