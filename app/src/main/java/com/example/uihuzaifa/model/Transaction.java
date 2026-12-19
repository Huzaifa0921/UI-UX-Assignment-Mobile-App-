package com.example.uihuzaifa.model;

public class Transaction {
    private long id;
    private String title;
    private double amount;
    private String category;
    private String type; // "INCOME" or "EXPENSE"
    private String date; // yyyy-MM-dd
    private String notes;

    public Transaction(long id, String title, double amount, String category, String type, String date, String notes) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.type = type;
        this.date = date;
        this.notes = notes;
    }

    public Transaction(String title, double amount, String category, String type, String date, String notes) {
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.type = type;
        this.date = date;
        this.notes = notes;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
