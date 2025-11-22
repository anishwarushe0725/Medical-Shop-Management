package com.medical.model;

import java.sql.Date;

public class TransactionRecord {
    private int id;
    private int distributorId;
    private double creditAmount; // Paid amount to distributor
    private double debitAmount;  // Pending amount to distributor
    private Date txnDate;

    // Default constructor
    public TransactionRecord() {
    }

    // Constructor without ID (for adding new transaction)
    public TransactionRecord(int distributorId, double creditAmount, double debitAmount, Date txnDate) {
        this.distributorId = distributorId;
        this.creditAmount = creditAmount;
        this.debitAmount = debitAmount;
        this.txnDate = txnDate;
    }

    // Constructor with ID (for retrieving from DB)
    public TransactionRecord(int id, int distributorId, double creditAmount, double debitAmount, Date txnDate) {
        this.id = id;
        this.distributorId = distributorId;
        this.creditAmount = creditAmount;
        this.debitAmount = debitAmount;
        this.txnDate = txnDate;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDistributorId() {
        return distributorId;
    }

    public void setDistributorId(int distributorId) {
        this.distributorId = distributorId;
    }

    public double getCreditAmount() {
        return creditAmount;
    }

    public void setCreditAmount(double creditAmount) {
        this.creditAmount = creditAmount;
    }

    public double getDebitAmount() {
        return debitAmount;
    }

    public void setDebitAmount(double debitAmount) {
        this.debitAmount = debitAmount;
    }

    public Date getTxnDate() {
        return txnDate;
    }

    public void setTxnDate(Date txnDate) {
        this.txnDate = txnDate;
    }

    // Optional: for debugging
    @Override
    public String toString() {
        return "TransactionRecord{" +
                "id=" + id +
                ", distributorId=" + distributorId +
                ", creditAmount=" + creditAmount +
                ", debitAmount=" + debitAmount +
                ", txnDate=" + txnDate +
                '}';
    }
}
