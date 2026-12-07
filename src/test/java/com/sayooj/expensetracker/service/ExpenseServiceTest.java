package com.sayooj.expensetracker.service;

import com.sayooj.expensetracker.exception.ExpenseNotFoundException;
import com.sayooj.expensetracker.model.Expense;
import com.sayooj.expensetracker.repository.InMemoryExpenseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static com.sayooj.expensetracker.model.Category.ENTERTAINMENT;
import static com.sayooj.expensetracker.model.Category.FOOD;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExpenseServiceTest {
    private ExpenseService expenseService;
    @BeforeEach
    void setUp(){
        expenseService=new ExpenseService(new InMemoryExpenseRepository());
    }

    @Test
    void addExpense(){
        Expense expense =expenseService.addExpense("testdec",new BigDecimal(270),FOOD, LocalDate.of(2026,12,21));
        assertEquals("testdec",expense.getDescription());
        assertEquals(new BigDecimal(270),expense.getAmount());
        assertEquals(FOOD,expense.getCategory());
        assertEquals(LocalDate.of(2026,12,21),expense.getDate());
        assertEquals(1L,expense.getId());
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentExpense(){
        assertThrows(ExpenseNotFoundException.class,()->expenseService.deleteExpense(99L));
    }

    @Test
    void filterExpensesByCategory(){
       expenseService.addExpense("testdec",new BigDecimal(270),FOOD, LocalDate.of(2026,12,21));
       expenseService.addExpense("testdec",new BigDecimal(290),ENTERTAINMENT, LocalDate.of(2026,12,29));
       expenseService.addExpense("testdec",new BigDecimal(870),FOOD, LocalDate.of(2026,12,11));
        List<Expense> expenses=expenseService.getExpensesByCategory(FOOD);
        assertEquals(2,expenses.size());
        assertEquals(FOOD,expenses.get(0).getCategory());
        assertEquals(FOOD,expenses.get(1).getCategory());
    }

    @Test
    void calculateTotalExpenseMonthly(){
        expenseService.addExpense("testdec",new BigDecimal(270),FOOD, LocalDate.of(2026,12,21));
        expenseService.addExpense("testdec",new BigDecimal(290),ENTERTAINMENT, LocalDate.of(2026,12,29));
        expenseService.addExpense("testdec",new BigDecimal(870),FOOD, LocalDate.of(2026,11,11));
        assertEquals(new BigDecimal("560"),expenseService.getTotalExpenseByMonth(2026,12));
    }

    @Test
    void shouldNotIncrementIdWhenValidationFails(){
        expenseService.addExpense("testdec",new BigDecimal(270),FOOD, LocalDate.of(2026,12,21));
        assertThrows(IllegalArgumentException.class,()->expenseService.addExpense("testdec",new BigDecimal("-80"),ENTERTAINMENT, LocalDate.of(2026,12,20)));
        Expense expense= expenseService.addExpense("testdec",new BigDecimal(870),FOOD, LocalDate.of(2026,11,11));
        assertEquals(2L,expense.getId());
    }

}
