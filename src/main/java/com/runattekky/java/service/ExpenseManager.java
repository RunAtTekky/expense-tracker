package com.runattekky.java.service;

import com.runattekky.java.entity.Expense;

import java.util.List;

public interface ExpenseManager {

  void addExpense(String description, int amount);

  void updateExpense(int id, String description, Integer amount);

  void deleteExpense(int id);

  Expense getExpense(int id);

  List<Expense> listExpenses();

  String summary();

  String summary(Integer month);

  void saveToStore();
}
