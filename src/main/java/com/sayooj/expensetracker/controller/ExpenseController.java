package com.sayooj.expensetracker.controller;

import com.sayooj.expensetracker.dto.CreateExpenseRequest;
import com.sayooj.expensetracker.model.Expense;
import com.sayooj.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    private final ExpenseService expenseService;
    public ExpenseController(ExpenseService expenseService){
        this.expenseService=expenseService;
    }
    @GetMapping
    public List<Expense> getAllExpenses(){

        return expenseService.getAllExpenses();
    }

    @PostMapping
    public ResponseEntity<Expense> createExpense(@RequestBody @Valid CreateExpenseRequest request){
        Expense saved= expenseService.addExpense(request.description(),request.amount(),request.category(),request.date());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id){
        expenseService.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }
}


