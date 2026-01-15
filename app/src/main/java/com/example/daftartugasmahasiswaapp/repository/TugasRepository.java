package com.example.daftartugasmahasiswaapp.repository;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.daftartugasmahasiswaapp.model.Tugas;
import com.example.daftartugasmahasiswaapp.database.DBHelper;

import java.util.ArrayList;

public class TugasRepository {

    DBHelper dbHelper;

    public TugasRepository(Context context) {
        dbHelper = new DBHelper(context);
    }

    // CREATE
    public void insert(Tugas t) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("matkul", t.getMataKuliah());
        cv.put("nama", t.getNamaTugas());
        cv.put("deadline", t.getDeadline());
        db.insert("tugas", null, cv);
    }

    // READ
    public ArrayList<Tugas> getAll() {
        ArrayList<Tugas> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM tugas", null);

        while (c.moveToNext()) {
            list.add(new Tugas(
                    c.getInt(0),
                    c.getString(1),
                    c.getString(2),
                    c.getString(3)
            ));
        }

        c.close();
        return list;
    }

    // UPDATE
    public void update(Tugas t) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("matkul", t.getMataKuliah());
        cv.put("nama", t.getNamaTugas());
        cv.put("deadline", t.getDeadline());

        db.update("tugas", cv, "id=?", new String[]{String.valueOf(t.getId())});
    }

    // DELETE
    public void delete(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete("tugas", "id=?", new String[]{String.valueOf(id)});
    }
}