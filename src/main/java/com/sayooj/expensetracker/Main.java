package com.sayooj.expensetracker;

import com.sayooj.expensetracker.repository.InMemoryExpenseRepository;
import com.sayooj.expensetracker.repository.PostgresExpenseRepository;
import com.sayooj.expensetracker.service.ExpenseService;
import com.sayooj.expensetracker.ui.ConsoleUI;
import io.github.cdimascio.dotenv.Dotenv;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Dotenv dotenv=Dotenv.configure().ignoreIfMissing().load();
        String url = dotenv.get("DB_URL", "jdbc:postgresql://localhost:5432/expense_tracker");
        String user = dotenv.get("DB_USER", "expense_user");
        String password = dotenv.get("DB_PASSWORD");
        PostgresExpenseRepository postgresExpenseRepository=new PostgresExpenseRepository(url,user,password);
        ExpenseService expenseService=new ExpenseService(postgresExpenseRepository);
        ConsoleUI consoleUI=new ConsoleUI(expenseService);
        consoleUI.start();
    }


}
