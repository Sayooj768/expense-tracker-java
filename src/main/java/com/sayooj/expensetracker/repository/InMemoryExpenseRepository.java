package com.sayooj.expensetracker.repository;
import com.sayooj.expensetracker.model.Expense;
import java.util.*;

public class InMemoryExpenseRepository implements ExpenseRepository{
    private final Map<Long, Expense> expenses = new LinkedHashMap<>();
    private long nextId = 1L;
    @Override
    public Expense save(Expense expense) {
        Expense savedExpense=new Expense(nextId, expense.getAmount(), expense.getCategory(), expense.getDescription(), expense.getDate());
        expenses.put(savedExpense.getId(),savedExpense);
        nextId++;
        return savedExpense;
    }

    @Override
    public List<Expense> findAll() {
        return new ArrayList<Expense>(expenses.values());
    }

    @Override
    public Optional<Expense> findById(Long id) {
        return Optional.ofNullable(expenses.get(id));
    }

    @Override
    public boolean deleteById(Long id) {
      return expenses.remove(id)!=null;
    }

    @Override
    public boolean updateById(Long id, Expense expense) {
        return false;
    }
}
