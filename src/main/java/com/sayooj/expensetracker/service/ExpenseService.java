package com.sayooj.expensetracker.service;

import com.sayooj.expensetracker.exception.ExpenseNotFoundException;
import com.sayooj.expensetracker.model.Category;
import com.sayooj.expensetracker.model.Expense;
import com.sayooj.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {
    private  final ExpenseRepository expenseRepository;
    public ExpenseService(ExpenseRepository expenseRepository){
        this.expenseRepository=expenseRepository;
    }

    public Expense addExpense(String desc, BigDecimal amount, Category category, LocalDate date) {
        Expense expense=new Expense(null,amount,category, desc, date);
        return expenseRepository.save(expense);
    }

    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    public Expense getExpenseById(Long id) {
        if(id==null){
            throw new IllegalArgumentException("the id can't be null");
        }

        return expenseRepository.findById(id).orElseThrow(()-> new ExpenseNotFoundException("the expense with id doesn't exists"));
    }

    public void deleteExpense(Long id) {
        if(id==null){
            throw new IllegalArgumentException("the id can't be null");
        }
        if (!expenseRepository.deleteById(id)) {
            throw new ExpenseNotFoundException("There is no expense with id " + id + " to be deleted");
        }
    }

    public List<Expense> getExpensesByCategory(Category category){
        if(category==null) {
        throw new IllegalArgumentException("the category can't be empty");
        }
        return expenseRepository.findAll().stream().filter(expense -> expense.getCategory()==category).toList();

    }

    public List<Expense> getExpenseByMonth(int year,int month){
        if(month>12 || month<1){
            throw  new IllegalArgumentException("Month must be between 1 to 12");

        }
        return expenseRepository.findAll().stream().filter(expense -> expense.getDate().getMonthValue()==month && expense.getDate().getYear()==year).toList();

    }
    public BigDecimal getTotalExpenseByMonth(int year,int month){
        return getExpenseByMonth(year,month).stream().map(expense -> expense.getAmount()).reduce(BigDecimal.ZERO,BigDecimal::add);
    }

    public boolean updateExpenseById(Long id,Expense expense){
        if(id==null){
            throw new IllegalArgumentException("the id can't be null");
        }
        if(!expenseRepository.updateById(id, expense)){
            throw new ExpenseNotFoundException("the expense with "+id+" does not exists");
        }
        return true;
    }


}
