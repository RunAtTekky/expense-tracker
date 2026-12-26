package com.runattekky.java.service;

import com.runattekky.java.entity.Expense;

import java.time.Instant;
import java.time.Month;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class ExpenseManagerImpl implements ExpenseManager {

  AtomicInteger nextId = new AtomicInteger(1);
  Map<Integer, Expense> expenseMap = new HashMap<>();

  @Override
  public void addExpense(String description, int amount) {
    int expenseId = nextId.getAndAdd(1);
    Expense expense = new Expense(expenseId, description, amount);
    expenseMap.put(expenseId, expense);
  }

  @Override
  public void updateExpense(int id, String description, int amount) {
    getExpense(id)
            .setDescription(description)
            .setAmount(amount);
  }

  @Override
  public void deleteExpense(int id) {
    getExpense(id);
    expenseMap.remove(id);
  }

  @Override
  public Expense getExpense(int id) {
    Expense expense = expenseMap.get(id);
    if (expense == null) {
      throw new IllegalArgumentException("Expense not found with id: " + id);
    }
    return expense;
  }

  @Override
  public List<Expense> listExpenses() {
    return expenseMap.values().stream().toList();
  }

  @Override
  public String summary() {
    return "Total expenses: " + calculateSummary(null);
  }

  @Override
  public String summary(Integer month) {
    return "Total expenses for month " + getMonth(month) + ": " + calculateSummary(getMonth(month));
  }

  private int calculateSummary(Month month) {
    return listExpenses().stream()
            .filter(expense -> month == null || getMonth(expense.getCreatedAt()).equals(month))
            .map(Expense::getAmount)
            .mapToInt(Integer::intValue)
            .sum();
  }

  private Month getMonth(Instant instant) {
    return instant.atZone(ZoneId.systemDefault()).getMonth();
  }

  private Month getMonth(Integer month) {
    return Month.of(month);
  }
}
