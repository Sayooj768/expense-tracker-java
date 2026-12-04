package com.sayooj.expensetracker.service;

import com.sayooj.expensetracker.exception.ExpenseNotFoundException;
import com.sayooj.expensetracker.model.Category;
import com.sayooj.expensetracker.model.Expense;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ExpenseService {
    private final Map<Long, Expense> expenses = new LinkedHashMap<>();
    private long nextId = 1L;

    public Expense addExpense(String desc, BigDecimal amount, Category category, LocalDate date) {
        Long id = nextId;
        Expense expense = new Expense(id, amount, category, desc, date);
        expenses.put(id, expense);
        nextId++;
        return expense;
    }

    public List<Expense> getAllExpenses() {
        return new ArrayList<>(expenses.values());
    }

    public Expense getExpenseById(Long id) {
        if(id==null){
            throw new IllegalArgumentException("the id can't be null");
        }
        Expense expense = expenses.get(id);
        if (expense == null) {
            throw new ExpenseNotFoundException("the expense with " + id + " doesn't exists");
        }
        return expense;
    }

    public void deleteExpense(Long id) {
        if(id==null){
            throw new IllegalArgumentException("the id can't be null");
        }
        if (expenses.remove(id) == null) {
            throw new ExpenseNotFoundException("there is no expense with " + id + " to be deleted");
        }
    }

    public List<Expense> getExpensesByCategory(Category category){
        if(category==null) {
        throw new IllegalArgumentException("the category can't be empty");
        }
        return expenses.values().stream().filter(expense -> expense.getCategory()==category).toList();

    }

    public List<Expense> getExpenseByMonth(int year,int month){
        if(month>12 || month<1){
            throw  new IllegalArgumentException("Month must be between 1 to 12");

        }
        return expenses.values().stream().filter(expense -> expense.getDate().getMonthValue()==month && expense.getDate().getYear()==year).toList();

    }
    public BigDecimal getTotalExpenseByMonth(int year,int month){
        return getExpenseByMonth(year,month).stream().map(expense -> expense.getAmount()).reduce(BigDecimal.ZERO,BigDecimal::add);
    }


}
