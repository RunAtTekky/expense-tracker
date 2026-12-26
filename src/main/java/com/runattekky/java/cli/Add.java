package com.runattekky.java.cli;

import com.runattekky.java.service.ExpenseManager;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(name = "add")
public class Add implements Callable<Integer> {

  @CommandLine.Option(names = {"--description", "-d"})
  private String description;

  @CommandLine.Option(names = {"--amount", "-a"})
  private int amount;

  @Override
  public Integer call() throws Exception {
    if (description == null) {
      System.out.println("Description can not be empty");
      return 1;
    }

    if (amount <= 0) {
      System.out.println("Amount should be positive. amount: " + amount);
      return 1;
    }

    expenseManager.addExpense(description, amount);
    expenseManager.saveToStore();
    return 0;
  }

  private final ExpenseManager expenseManager;

  public Add(ExpenseManager expenseManager) {
    this.expenseManager = expenseManager;
  }
}
