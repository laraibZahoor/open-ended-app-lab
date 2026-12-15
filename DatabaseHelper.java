package com.example.expensetracker;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "expense_tracker.db";
    public DatabaseHelper(Context context) { super(context, DB_NAME, null, 1); }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE transactions (id INTEGER PRIMARY KEY AUTOINCREMENT, type TEXT, amount REAL, category TEXT, date TEXT, description TEXT)");
    }
    @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS transactions"); onCreate(db);
    }
    public boolean addTransaction(String type, double amount, String category, String date, String description) {
        ContentValues v = new ContentValues();
        v.put("type", type); v.put("amount", amount); v.put("category", category);
        v.put("date", date); v.put("description", description);
        return getWritableDatabase().insert("transactions", null, v) != -1;
    }
    public ArrayList<Transaction> getAllTransactions() {
        ArrayList<Transaction> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery("SELECT * FROM transactions ORDER BY date DESC, id DESC", null);
        try {
            while (c.moveToNext()) list.add(new Transaction(c.getInt(0), c.getString(1), c.getDouble(2),
                    c.getString(3), c.getString(4), c.getString(5)));
        } finally { c.close(); }
        return list;
    }
    public boolean deleteTransaction(int id) {
        return getWritableDatabase().delete("transactions", "id=?", new String[]{String.valueOf(id)}) > 0;
    }
    public double getTotal(String type, String month) {
        Cursor c = getReadableDatabase().rawQuery(
            "SELECT COALESCE(SUM(amount),0) FROM transactions WHERE type=? AND date LIKE ?",
            new String[]{type, month + "%"});
        double total = 0; if (c.moveToFirst()) total = c.getDouble(0); c.close(); return total;
    }
    public double getAllTotal(String type) {
        Cursor c = getReadableDatabase().rawQuery("SELECT COALESCE(SUM(amount),0) FROM transactions WHERE type=?", new String[]{type});
        double total = 0; if (c.moveToFirst()) total = c.getDouble(0); c.close(); return total;
    }
}
