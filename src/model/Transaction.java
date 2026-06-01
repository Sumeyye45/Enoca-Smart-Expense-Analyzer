package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

public class Transaction implements Serializable {

    private String id;
    private TransactionType type;
    private Category category;
    private double amount;
    private Currency currency;
    private LocalDate date;
    private String note;

    public Transaction(TransactionType type, Category category,
                       double amount, Currency currency,
                       LocalDate date, String note) {

        this.id = UUID.randomUUID().toString();
        this.type = type;
        this.category = category;
        this.amount = amount;
        this.currency = currency;
        this.date = date;
        this.note = note;
    }

    // GETTERS
    public String getId() { return id; }
    public TransactionType getType() { return type; }
    public Category getCategory() { return category; }
    public double getAmount() { return amount; }
    public Currency getCurrency() { return currency; }
    public LocalDate getDate() { return date; }
    public String getNote() { return note; }
}