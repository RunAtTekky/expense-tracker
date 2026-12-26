package com.runattekky.java.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Month;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ExpenseManagerImplTest {

  @TempDir
  private Path tempDir;

  private Path FILE_PATH;

  private ExpenseManager expenseManager;

  @BeforeEach
  void setup() throws IOException {
    FILE_PATH = tempDir.resolve("expenses.json");
    Files.writeString(FILE_PATH, "[]");
    expenseManager = new ExpenseManagerImpl(FILE_PATH);
  }

  @Test
  void saveToStore() {
    expenseManager.addExpense("test1", 10);
    expenseManager.saveToStore();
    expenseManager = new ExpenseManagerImpl(FILE_PATH);

    var expense = expenseManager.getExpense(1);
    assertEquals("test1", expense.getDescription());
    assertEquals(10, expense.getAmount());
  }

  @Test
  void addExpense() {
    expenseManager.addExpense("test1", 10);

    var expense = expenseManager.getExpense(1);

    assertEquals("test1", expense.getDescription());
    assertEquals(10, expense.getAmount());
  }

  @Test
  void updateExpense() {
    expenseManager.addExpense("test1", 10);
    expenseManager.updateExpense(1, "test9", 5);

    var expense = expenseManager.getExpense(1);

    assertEquals("test9", expense.getDescription());
    assertEquals(5, expense.getAmount());
  }

  @Test
  void deleteExpense() {
    expenseManager.addExpense("test1", 10);
    expenseManager.deleteExpense(1);
    assertThrows(IllegalArgumentException.class, () -> expenseManager.getExpense(1));
  }

  @Test
  void getExpense() {
    expenseManager.addExpense("test1", 10);
    var expense = expenseManager.getExpense(1);

    assertEquals("test1", expense.getDescription());
    assertEquals(10, expense.getAmount());
  }

  @Test
  void listExpenses() {
    expenseManager.addExpense("test1", 10);
    expenseManager.addExpense("test2", 20);
    var list = expenseManager.listExpenses();

    assertEquals("test1", list.getFirst().getDescription());
    assertEquals("test2", list.get(1).getDescription());

    assertEquals(10, list.getFirst().getAmount());
    assertEquals(20, list.get(1).getAmount());
  }

  @Test
  void summary() {
    expenseManager.addExpense("test1", 10);
    expenseManager.addExpense("test2", 20);

    String summary = expenseManager.summary();
    assertEquals("Total expenses: " + 30, summary);
  }

  @Test
  void testSummary() {
    expenseManager.addExpense("test1", 10);
    expenseManager.addExpense("test2", 20);

    Month month = expenseManager.getExpense(1).getCreatedAt().atZone(ZoneId.systemDefault()).getMonth();

    String summary = expenseManager.summary(month.getValue());

    String expectedSummary = "Total expenses for month " + month + ": " + 30;
    assertEquals(expectedSummary, summary);
  }
}