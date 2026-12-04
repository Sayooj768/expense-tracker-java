package com.sayooj.expensetracker.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class Expense {
    private Long id;
    private BigDecimal amount;
    private Category category;
    private String description;
    private LocalDate date;

    public Expense(Long id, BigDecimal amount, Category category, String description, LocalDate date) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("the amount should be greater tha zero");
        }
        if (date == null) {
            throw new IllegalArgumentException("the date can't be empty");
        }
        if (description == null) {
            description = " ";
        }
        this.id = id;
        this.amount = amount;
        this.category = Objects.requireNonNull(category, "the category can't be empty");
        this.description = description.trim();
        this.date = date;


    }

    public Long getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Category getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "expense{ id: " + id + ", amount:" + amount + ", category:" + category + ", description:" + description + " ,date:" + date+" }";
    }

}
