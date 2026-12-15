package com.example.expensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.app.Activity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends Activity {
    DatabaseHelper db;
    TextView balance, income, expense;
    RecyclerView recent;
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        db = new DatabaseHelper(this);
        balance=findViewById(R.id.tvBalance); income=findViewById(R.id.tvIncome);
        expense=findViewById(R.id.tvExpense); recent=findViewById(R.id.recentList);
        recent.setLayoutManager(new LinearLayoutManager(this));
        findViewById(R.id.btnAdd).setOnClickListener(v -> startActivity(new Intent(this, AddExpenseActivity.class)));
        findViewById(R.id.btnHistory).setOnClickListener(v -> startActivity(new Intent(this, HistoryActivity.class)));
        findViewById(R.id.btnReport).setOnClickListener(v -> startActivity(new Intent(this, ReportActivity.class)));
    }
    @Override protected void onResume() { super.onResume(); refresh(); }
    private void refresh() {
        double i=db.getAllTotal("Income"), e=db.getAllTotal("Expense");
        income.setText(String.format(Locale.getDefault(),"Rs. %.2f",i));
        expense.setText(String.format(Locale.getDefault(),"Rs. %.2f",e));
        balance.setText(String.format(Locale.getDefault(),"Rs. %.2f",i-e));
        ArrayList<Transaction> all=db.getAllTransactions();
        ArrayList<Transaction> latest=new ArrayList<>(all.subList(0, Math.min(5, all.size())));
        recent.setAdapter(new TransactionAdapter(latest, db, this::refresh));
    }
}
