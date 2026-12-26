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
    expenseManager.addExpense(description, amount);
    expenseManager.saveToStore();
    System.out.println("Added expense with description: " + description + " amount: " + amount);
    return 0;
  }

  private final ExpenseManager expenseManager;

  public Add(ExpenseManager expenseManager) {
    this.expenseManager = expenseManager;
  }
}
