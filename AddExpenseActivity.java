package com.example.expensetracker;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddExpenseActivity extends Activity {
    DatabaseHelper db;
    EditText amount, date, description;
    Spinner type, category;
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState); setContentView(R.layout.activity_add_expense);
        db=new DatabaseHelper(this);
        type=findViewById(R.id.spType); category=findViewById(R.id.spCategory);
        amount=findViewById(R.id.etAmount); date=findViewById(R.id.etDate); description=findViewById(R.id.etDescription);
        setSpinner(type, new String[]{"Expense","Income"});
        setSpinner(category, new String[]{"Food","Shopping","Transport","Education","Bills","Health","Salary","Other"});
        date.setText(new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date()));
        findViewById(R.id.btnSave).setOnClickListener(v -> save());
    }
    private void setSpinner(Spinner s, String[] values) {
        ArrayAdapter<String> a=new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, values);
        a.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); s.setAdapter(a);
    }
    private void save() {
        String raw=amount.getText().toString().trim(), d=date.getText().toString().trim();
        if(raw.isEmpty() || d.isEmpty()) { Toast.makeText(this,"Please enter amount and date",Toast.LENGTH_SHORT).show(); return; }
        double value;
        try { value=Double.parseDouble(raw); } catch(Exception ex) { Toast.makeText(this,"Enter a valid amount",Toast.LENGTH_SHORT).show(); return; }
        if(value<=0) { Toast.makeText(this,"Amount must be greater than zero",Toast.LENGTH_SHORT).show(); return; }
        if(!d.matches("\\d{4}-\\d{2}-\\d{2}")) { Toast.makeText(this,"Use date format YYYY-MM-DD",Toast.LENGTH_SHORT).show(); return; }
        boolean ok=db.addTransaction(type.getSelectedItem().toString(),value,category.getSelectedItem().toString(),d,description.getText().toString().trim());
        if(ok) { new AlertDialog.Builder(this).setTitle("Saved").setMessage("Transaction saved successfully.")
            .setPositiveButton("OK",(dialog,which)->finish()).show(); }
        else Toast.makeText(this,"Could not save transaction",Toast.LENGTH_SHORT).show();
    }
}
