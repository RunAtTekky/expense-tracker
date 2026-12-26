package com.runattekky.java.cli;

import com.runattekky.java.service.ExpenseManager;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(name = "update")
public class Update implements Callable<Integer> {
  private final ExpenseManager expenseManager;

  @CommandLine.Option(names = {"--id", "-i"})
  private Integer expenseId;

  @CommandLine.Option(names = {"--description", "-d"})
  private String description;

  @CommandLine.Option(names = {"--amount", "-a"})
  private Integer amount;


  @Override
  public Integer call() throws Exception {
    if (expenseId == null) {
      System.out.println("No ID provided.");
      return 1;
    }
    if (amount == null && description == null) {
      System.out.println("Nothing to update.");
      return 1;
    }
    if (amount != null && amount <= 0) {
      System.out.println("Amount should be positive. amount given: " + amount);
      return 1;
    }
    expenseManager.updateExpense(expenseId, description, amount);
    expenseManager.saveToStore();
    return 0;
  }


  public Update(ExpenseManager expenseManager) {
    this.expenseManager = expenseManager;
  }
}
