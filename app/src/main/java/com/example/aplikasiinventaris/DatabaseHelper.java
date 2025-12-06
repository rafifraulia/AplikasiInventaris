package com.example.aplikasiinventaris;

import android.content.Context;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteDatabase;
import android.content.ContentValues;
import android.database.Cursor;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "inventaris.db";
    public static final int DB_VERSION = 1;

    public static final String TBL_BARANG = "barang";
    public static final String COL_ID = "id";
    public static final String COL_NAMA = "nama";
    public static final String COL_JUMLAH = "jumlah";
    public static final String COL_HARGA = "harga";
    public static final String COL_LOKASI = "lokasi";

    public DatabaseHelper(Context ctx) { super(ctx, DB_NAME, null, DB_VERSION); }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String create = "CREATE TABLE " + TBL_BARANG + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAMA + " TEXT NOT NULL, " +
                COL_JUMLAH + " INTEGER NOT NULL, " +
                COL_HARGA + " REAL NOT NULL, " +
                COL_LOKASI + " TEXT" +
                ")";
        db.execSQL(create);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TBL_BARANG);
        onCreate(db);
    }

    // CREATE
    public long insertBarang(String nama, int jumlah, double harga, String lokasi) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAMA, nama);
        cv.put(COL_JUMLAH, jumlah);
        cv.put(COL_HARGA, harga);
        cv.put(COL_LOKASI, lokasi);
        return db.insert(TBL_BARANG, null, cv);
    }

    // READ all
    public List<Barang> getAllBarang() {
        List<Barang> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TBL_BARANG + " ORDER BY " + COL_ID + " DESC", null);
        if (c.moveToFirst()) {
            do {
                Barang b = new Barang(
                        c.getInt(c.getColumnIndexOrThrow(COL_ID)),
                        c.getString(c.getColumnIndexOrThrow(COL_NAMA)),
                        c.getInt(c.getColumnIndexOrThrow(COL_JUMLAH)),
                        c.getDouble(c.getColumnIndexOrThrow(COL_HARGA)),
                        c.getString(c.getColumnIndexOrThrow(COL_LOKASI))
                );
                list.add(b);
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    // READ by id
    public Barang getBarangById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TBL_BARANG + " WHERE " + COL_ID + "=?",
                new String[]{String.valueOf(id)});
        Barang b = null;
        if (c.moveToFirst()) {
            b = new Barang(
                    c.getInt(c.getColumnIndexOrThrow(COL_ID)),
                    c.getString(c.getColumnIndexOrThrow(COL_NAMA)),
                    c.getInt(c.getColumnIndexOrThrow(COL_JUMLAH)),
                    c.getDouble(c.getColumnIndexOrThrow(COL_HARGA)),
                    c.getString(c.getColumnIndexOrThrow(COL_LOKASI))
            );
        }
        c.close();
        return b;
    }

    // UPDATE
    public int updateBarang(Barang b) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAMA, b.getNama());
        cv.put(COL_JUMLAH, b.getJumlah());
        cv.put(COL_HARGA, b.getHarga());
        cv.put(COL_LOKASI, b.getLokasi());
        return db.update(TBL_BARANG, cv, COL_ID + "=?",
                new String[]{String.valueOf(b.getId())});
    }

    // DELETE
    public int deleteBarang(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TBL_BARANG, COL_ID + "=?", new String[]{String.valueOf(id)});
    }
}
