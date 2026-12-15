package com.example.expensetracker;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class HistoryActivity extends Activity {
    DatabaseHelper db;
    RecyclerView list;
    TextView empty;
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState); setContentView(R.layout.activity_history);
        db=new DatabaseHelper(this); list=findViewById(R.id.historyList); empty=findViewById(R.id.tvEmpty);
        list.setLayoutManager(new LinearLayoutManager(this)); refresh();
    }
    private void refresh() {
        java.util.ArrayList<Transaction> data=db.getAllTransactions();
        empty.setVisibility(data.isEmpty()?View.VISIBLE:View.GONE);
        list.setAdapter(new TransactionAdapter(data,db,this::refresh));
    }
}
