package com.sayooj.expensetracker.dto;

import com.sayooj.expensetracker.model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateExpenseRequest(@NotNull(message = "Amount is required")
   @Positive(message = "Amount should be greater than zero") BigDecimal amount,
   @NotNull(message = "Category can't be null") Category category,
   @NotBlank String description, @NotNull LocalDate date) {
}
