package com.example.examenpractico;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "empresa.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE_NAME = "empresa";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_NAME + "(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT, telefonos TEXT, domicilio TEXT, observaciones TEXT, contacto TEXT, abreviatura TEXT)");


    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }
    public void insertEmpresa(String nombre, String telefonos, String domicilios, String observaciones, String contacto, String abreviatura)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", nombre);
        values.put("telefonos", telefonos);
        values.put("domicilios", domicilios);
        values.put("observaciones", observaciones);
        values.put("contacto", contacto);
        values.put("abreviatura", abreviatura);
        db.insert(TABLE_NAME, null, values);
        db.close();
    }
    public List<Empresa> getALLEmpresas(){
        List<Empresa> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
        if (c.moveToFirst()) {
            do {
                Empresa e = new Empresa();
                e.setId(c.getInt(0));
                e.setNombre(c.getString(1));
                e.setTelefonos(c.getString(2));
                e.setDomicilios(c.getString(3));
                e.setObservaciones(c.getString(4));
                e.setContacto(c.getString(5));
                e.setAbreviatura(c.getString(6));
                list.add(e);
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return list;
    }

    public void updateEmpresa(int id, String nombre, String telefonos, String domicilios, String observaciones, String contacto, String abreviatura)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", nombre);
        values.put("telefonos", telefonos);
        values.put("domicilios", domicilios);
        values.put("observaciones", observaciones);
        values.put("contacto", contacto);
        values.put("abreviatura", abreviatura);
        db.update(TABLE_NAME, values, "id=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public void DeleteEmoji(int id)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, "id=?", new String[]{String.valueOf(id)});
        db.close();
    }
    public boolean isEmpty() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_NAME, null);
        c.moveToFirst();
        int count = c.getInt(0);
        c.close();
        db.close();
        return count == 0;
    }

}
