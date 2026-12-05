package com.sayooj.expensetracker.ui;

import com.sayooj.expensetracker.exception.ExpenseNotFoundException;
import com.sayooj.expensetracker.model.Category;
import com.sayooj.expensetracker.service.ExpenseService;

import java.math.BigDecimal;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public class ConsoleUI {
    private final ExpenseService expenseService;
    private final Scanner scanner;

    public ConsoleUI(ExpenseService expenseService) {
        this.expenseService = expenseService;
        this.scanner = new Scanner(System.in);
    }
    private void createExpense(){
        BigDecimal amount;
        System.out.println("enter the amount:");
        amount=new BigDecimal(scanner.nextLine().trim());
        System.out.println("enter the description:");
        String desc=scanner.nextLine().trim();
        System.out.println("enter the date(yyyy-mm-dd):");
        LocalDate date=LocalDate.parse(scanner.nextLine().trim());
        System.out.println("enter the category");
        Category category=Category.valueOf(scanner.nextLine().trim().toUpperCase());
        expenseService.addExpense(desc,amount,category,date);
    }

    private void viewAllExpenses(){
        System.out.println(expenseService.getAllExpenses());
    }
    private  void viewExpenseByCategory(){
        System.out.println(Arrays.toString(Category.values()));
        System.out.println("enter the category:");
        Category category=Category.valueOf(scanner.nextLine().trim().toUpperCase());
        System.out.println(expenseService.getExpensesByCategory(category));
    }

    private  void viewMonthlySummary(){
        System.out.println("enter the year:");
        int year=Integer.parseInt(scanner.nextLine().trim());
        System.out.println("enter the month:");
        int month=Integer.parseInt(scanner.nextLine().trim());
        System.out.println(expenseService.getExpenseByMonth(year,month));
        BigDecimal total=expenseService.getTotalExpenseByMonth(year,month);
        System.out.println("total :"+total);

    }

    private  void deleteExpense(){
        System.out.println("enter the expense id to delete");
        Long id=Long.parseLong(scanner.nextLine().trim());
        expenseService.deleteExpense(id);
    }

    public void start(){
        try {
            int choice;
            while (true) {
                System.out.println("1. Add Expense\n2. View All Expenses\n3. View Expenses by Category\n4. View Monthly Summary\n5. Delete Expense\n0. Exit");
                choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice == 0) {
                    break;
                }
                switch (choice) {
                    case 1:
                        createExpense();
                        break;
                    case 2:
                        viewAllExpenses();
                        break;
                    case 3:
                        viewExpenseByCategory();
                        break;
                    case 4:
                        viewMonthlySummary();
                        break;
                    case 5:
                        deleteExpense();
                        break;
                    default:
                        System.out.println("enter a valid input");

                }
            }
        } catch (DateTimeException e) {
            System.out.println("invalid date format ,please use yyyy-mm-dd format");
        }catch (ExpenseNotFoundException | IllegalArgumentException e){
            System.out.println("error:"+e.getMessage());
        }
    }
}
