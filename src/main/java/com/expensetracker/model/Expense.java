package com.expensetracker.model;

import java.sql.Date;

public class Expense {

    private int id;
    private String title;
    private String category;
    private double amount;
    private Date expenseDate;

    // No-arg constructor
    public Expense() {
    }

    // Constructor without id (for insert)
    public Expense(String title, String category, double amount, Date expenseDate) {
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.expenseDate = expenseDate;
    }

    // Constructor with id (for fetch)
    public Expense(int id, String title, String category, double amount, Date expenseDate) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.expenseDate = expenseDate;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Date getExpenseDate() {
        return expenseDate;
    }

    public void setExpenseDate(Date expenseDate) {
        this.expenseDate = expenseDate;
    }
}
