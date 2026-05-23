package org.InstaDot.Model;


import java.time.LocalDate;

public class Transaction {

    private String type;
    private double amount;
    private LocalDate date;
    // Constructor
    public Transaction(String type,
                       double amount,
                       LocalDate date) {

        this.type = type;
        this.amount = amount;
        this.date = date;
    }
    // Getter Methods
    public String getType() {
        return type;
    }
    public double getAmount() {
        return amount;
    }
    public LocalDate getDate() {
        return date;
    }
    // toString()
    @Override
    public String toString() {
        return type + " | "
                + amount + " | "
                + date;
    }
}
