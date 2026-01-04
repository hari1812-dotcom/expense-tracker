package com.haripriya.expensetracker.controller;

import com.haripriya.expensetracker.model.Expense;
import com.haripriya.expensetracker.repository.ExpenseRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseRepository expenseRepository;

    public ExpenseController(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    // ✅ TEST
    @GetMapping("/test")
    public String test() {
        return "Expense Controller is Working ✅";
    }

    // ✅ GET ALL
    @GetMapping
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // ✅ POST (THIS IS IMPORTANT)
    @PostMapping
    public Expense createExpense(@RequestBody Expense expense) {
        return expenseRepository.save(expense);
    }
}
