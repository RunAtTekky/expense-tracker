package com.runattekky.java.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.runattekky.java.entity.Expense;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.Month;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ExpenseManagerImpl implements ExpenseManager {

  AtomicInteger nextId = new AtomicInteger(1);
  Map<Integer, Expense> expenseMap = new HashMap<>();

  ObjectMapper mapper = new ObjectMapper()
          .registerModule(new JavaTimeModule())
          .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

  private static Path FILE_PATH;

  public ExpenseManagerImpl() {
    FILE_PATH = Path.of("src/main/resources/expenses.json");
    this(FILE_PATH);
  }

  ExpenseManagerImpl(Path file) {
    try {
      // Create directory; silently fail if already exists
      Files.createDirectories(file.getParent());

      // Check if file exists; if not: create file
      if (Files.notExists(file)) {
        Files.createFile(file);
      }

      String json = Files.readString(file);
      List<Expense> expenses = mapper.readValue(json, new TypeReference<List<Expense>>() {});

      int maxExpenseId = expenses.stream()
              .mapToInt(Expense::getExpenseId)
              .max().orElse(1);

      nextId = new AtomicInteger(maxExpenseId + 1);

      System.out.println("These are the expenses loaded from file: " + file);
      System.out.println(expenses);

      expenseMap = toExpenseMap(expenses);
    } catch (IOException e) {
      throw new IllegalStateException(e);
    }
  }

  private static Map<Integer, Expense> toExpenseMap(List<Expense> expenses) {
    return expenses.stream()
            .collect(Collectors.toMap(
                    Expense::getExpenseId,
                    Function.identity()
            ));
  }

  @Override
  public void saveToStore() {
    saveToStore(FILE_PATH);
  }

  private void saveToStore(Path file) {
    try {
      String json = mapper.writeValueAsString(listExpenses());
      Files.writeString(file, json);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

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
