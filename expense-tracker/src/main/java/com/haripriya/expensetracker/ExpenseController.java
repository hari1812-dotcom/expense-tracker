package com.haripriya.expensetracker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExpenseController {

    @GetMapping("/")
    public String home() {
        return "Expense Tracker Backend is Running!";
    }
}

