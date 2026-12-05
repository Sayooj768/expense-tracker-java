package com.sayooj.expensetracker;

import com.sayooj.expensetracker.service.ExpenseService;
import com.sayooj.expensetracker.ui.ConsoleUI;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseService expenseService=new ExpenseService();
        ConsoleUI consoleUI=new ConsoleUI(expenseService);
        consoleUI.start();
    }


}
