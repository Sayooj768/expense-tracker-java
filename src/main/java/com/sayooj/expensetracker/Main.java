package com.sayooj.expensetracker;

import com.sayooj.expensetracker.repository.InMemoryExpenseRepository;
import com.sayooj.expensetracker.repository.PostgresExpenseRepository;
import com.sayooj.expensetracker.service.ExpenseService;
import com.sayooj.expensetracker.ui.ConsoleUI;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;
@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class,args);
    }


}
