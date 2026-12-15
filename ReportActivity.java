package com.example.expensetracker;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ReportActivity extends Activity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState); setContentView(R.layout.activity_report);
        DatabaseHelper db=new DatabaseHelper(this);
        String month=new SimpleDateFormat("yyyy-MM", Locale.US).format(new Date());
        double i=db.getTotal("Income",month), e=db.getTotal("Expense",month);
        ((TextView)findViewById(R.id.tvMonth)).setText("Summary for " + month);
        ((TextView)findViewById(R.id.tvReportIncome)).setText(String.format(Locale.getDefault(),"Rs. %.2f",i));
        ((TextView)findViewById(R.id.tvReportExpense)).setText(String.format(Locale.getDefault(),"Rs. %.2f",e));
        ((TextView)findViewById(R.id.tvSavings)).setText(String.format(Locale.getDefault(),"Rs. %.2f",i-e));
    }
}
