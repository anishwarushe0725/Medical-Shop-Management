package com.medical.model;

import java.sql.Date;

public class DailyBusiness {
    private int id;
    private Date bizDate;  // Date of the business
    private double amount; // Earning of the day

    // Default constructor
    public DailyBusiness() {
    }

    // Constructor without ID (for adding new record)
    public DailyBusiness(Date bizDate, double amount) {
        this.bizDate = bizDate;
        this.amount = amount;
    }

    // Constructor with ID (for retrieving from DB)
    public DailyBusiness(int id, Date bizDate, double amount) {
        this.id = id;
        this.bizDate = bizDate;
        this.amount = amount;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getBizDate() {
        return bizDate;
    }

    public void setBizDate(Date bizDate) {
        this.bizDate = bizDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    // Optional: for debugging
    @Override
    public String toString() {
        return "DailyBusiness{" +
                "id=" + id +
                ", bizDate=" + bizDate +
                ", amount=" + amount +
                '}';
    }
}
