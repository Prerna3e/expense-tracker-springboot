package com.example.expensetracker.service;

import com.example.expensetracker.model.Expense;
import com.example.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final ExpenseRepository repo;

    public ExpenseService(ExpenseRepository repo) {
        this.repo = repo;
    }

    public Expense addExpense(Expense expense) {
        return repo.save(expense);
    }

    public List<Expense> getAllExpenses() {
        return repo.findAll();
    }

    public double getTotalExpense() {
        return repo.findAll().stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    public Map<String, Double> getExpenseByCategory() {
        return repo.findAll().stream()
                .collect(Collectors.groupingBy(
                        Expense::getCategory,
                        Collectors.summingDouble(Expense::getAmount)
                ));
    }
    public Expense updateExpense(Long id, Expense newExpense) {
        return repo.findById(id).map(expense -> {
            expense.setCategory(newExpense.getCategory());
            expense.setAmount(newExpense.getAmount());
            expense.setDate(newExpense.getDate());
            return repo.save(expense);
        }).orElseThrow(() -> new RuntimeException("Expense not found with id: " + id));
    }

    public void deleteExpense(Long id) {
        repo.deleteById(id);
    }
}
