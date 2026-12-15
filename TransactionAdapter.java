package com.example.expensetracker;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Locale;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.Holder> {
    private final ArrayList<Transaction> items;
    private final DatabaseHelper db;
    private final Runnable refresh;
    public TransactionAdapter(ArrayList<Transaction> items, DatabaseHelper db, Runnable refresh) {
        this.items = items; this.db = db; this.refresh = refresh;
    }
    @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_transaction, parent, false);
        return new Holder(v);
    }
    @Override public void onBindViewHolder(@NonNull Holder h, int position) {
        Transaction t = items.get(position);
        h.category.setText(t.category);
        h.info.setText(t.date + (t.description == null || t.description.isEmpty() ? "" : " • " + t.description));
        boolean income = "Income".equals(t.type);
        h.amount.setText((income ? "+ " : "- ") + String.format(Locale.getDefault(), "Rs. %.2f", t.amount));
        h.amount.setTextColor(h.itemView.getContext().getColor(income ? R.color.green : R.color.red));
        h.itemView.setOnLongClickListener(v -> {
            new AlertDialog.Builder(v.getContext()).setTitle("Delete transaction?")
                .setMessage("This record will be permanently deleted.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Delete", (d, w) -> { db.deleteTransaction(t.id); refresh.run(); })
                .show();
            return true;
        });
    }
    @Override public int getItemCount() { return items.size(); }
    static class Holder extends RecyclerView.ViewHolder {
        TextView category, info, amount;
        Holder(View v) { super(v); category=v.findViewById(R.id.tvItemCategory);
            info=v.findViewById(R.id.tvItemInfo); amount=v.findViewById(R.id.tvItemAmount); }
    }
}
