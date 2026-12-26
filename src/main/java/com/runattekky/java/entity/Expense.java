package com.runattekky.java.entity;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

public class Expense {
  private int expenseId;
  private String description;
  private int amount;
  private Instant createdAt;
  private Instant updatedAt;

  public Expense() {}

  public Expense(int expenseId, String description, int amount) {
    this.expenseId = expenseId;
    this.description = description;
    this.amount = amount;
    this.createdAt = Instant.now();
    this.updatedAt = Instant.now();
  }

  public int getAmount() {
    return amount;
  }

  public void setAmount(int amount) {
    this.amount = amount;
    updatedAt = Instant.now();
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
    updatedAt = Instant.now();
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public Instant getUpdatedAt() {
    return updatedAt;
  }

  public int getExpenseId() {
    return expenseId;
  }

  @Override
  public String toString() {
    LocalDate createdAtDate = LocalDate.ofInstant(createdAt, ZoneId.systemDefault());
    return String.format("# %d\t\t%s\t%s\t\t\t%d", expenseId, createdAtDate, description, amount);
  }
}
