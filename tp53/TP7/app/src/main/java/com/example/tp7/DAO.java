package com.example.tp7;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteAbortException;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class DAO {
    protected SQLiteDatabase db=null;
    protected  MyDatabaseHelper dbHelper=null;
    public DAO (Context context){
        dbHelper=new MyDatabaseHelper(context);
    }
    public SQLiteDatabase openWrite(){
        db=dbHelper.getWritableDatabase();
        return db;
    }
    public SQLiteDatabase openRead(){
        db=dbHelper.getReadableDatabase();
        return db;
    }
    public void addOffre(Offre o){
        db=openWrite();
        ContentValues values=new ContentValues();
        values.put(MyDatabaseHelper.KEY_POSTE,o.getPoste());
        values.put(MyDatabaseHelper.KEY_DESCRIPTION,o.getDescription());
        db.insert(MyDatabaseHelper.TABLE_OFFRE,null,values);
        db.close();



    }
    public int updateOffre(Offre o){
        db=openWrite();
        ContentValues values= new ContentValues();
        values.put(MyDatabaseHelper.KEY_POSTE,o.getPoste());
        values.put(MyDatabaseHelper.KEY_DESCRIPTION,o.getDescription());
        return  db.update(MyDatabaseHelper.TABLE_OFFRE,values,MyDatabaseHelper.KEY_ID+"=?",new String[]{String.valueOf(o.getId())});


    }
    public void deleteOffre(Offre o){
        db=openWrite();
        db.delete(MyDatabaseHelper.TABLE_OFFRE,MyDatabaseHelper.KEY_ID+"=?",new String[]{String.valueOf(o.getId())});
        db.close();

    }
    public List<Offre> getAllOffre() {
        List<Offre> offres = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + MyDatabaseHelper.TABLE_OFFRE;
        db = openRead();
        Cursor cursor = db.rawQuery(selectQuery, null);
        if (cursor.moveToFirst()) {
            do {
                Offre o = new Offre(cursor.getInt(0), cursor.getString(1), cursor.getString(2));
                offres.add(o);
            } while (cursor.moveToNext());
        }
        return offres;
    }


}
