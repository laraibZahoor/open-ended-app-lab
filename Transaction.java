package com.example.expensetracker;

public class Transaction {
    public int id;
    public String type, category, date, description;
    public double amount;

    public Transaction(int id, String type, double amount, String category, String date, String description) {
        this.id = id; this.type = type; this.amount = amount;
        this.category = category; this.date = date; this.description = description;
    }
}
