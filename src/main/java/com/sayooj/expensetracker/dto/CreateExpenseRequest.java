package com.sayooj.expensetracker.dto;

import com.sayooj.expensetracker.model.Category;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateExpenseRequest(BigDecimal amount, Category category, String description, LocalDate date) {
}
