package com.runattekky.java.entity;

import java.time.Instant;
import java.util.Date;

public class Expense {
  private String description;
  private int amount;
  private Instant createdAt;
  private Instant updatedAt;

  public Expense(String description, int amount) {
    this.description = description;
    this.amount = amount;
    this.createdAt = Instant.now();
    this.updatedAt = Instant.now();
  }

  public String getDescription() {
    return description;
  }

  public int getAmount() {
    return amount;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public void setAmount(int amount) {
    this.amount = amount;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public Instant getUpdatedAt() {
    return updatedAt;
  }
}
