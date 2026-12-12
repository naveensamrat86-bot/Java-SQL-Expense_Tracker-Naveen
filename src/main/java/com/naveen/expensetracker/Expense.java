package com.naveen.expensetracker;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Expense {
    private final long id;
    private final BigDecimal amount;
    private final String category;
    private final LocalDate date;
    private final String description;

    public Expense(long id, BigDecimal amount, String category, LocalDate date, String description) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.description = description;
    }
    public long getId() { return id; }
    public BigDecimal getAmount() { return amount; }
    public String getCategory() { return category; }
    public LocalDate getDate() { return date; }
    public String getDescription() { return description; }
}
