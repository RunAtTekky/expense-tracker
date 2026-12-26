package com.runattekky.java.service;

import com.runattekky.java.entity.Expense;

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

  }

  @Override
  public void deleteExpense(int id) {

  }

  @Override
  public List<Expense> listExpenses() {
    return expenseMap.values().stream().toList();
  }

  @Override
  public String summary() {
    return "";
  }

  @Override
  public String summary(Integer month) {
    return "";
  }
}
