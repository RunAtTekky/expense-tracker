package com.runattekky.java.cli;

import com.runattekky.java.service.ExpenseManager;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(name = "update")
public class Update implements Callable<Integer> {
  private final ExpenseManager expenseManager;

  @CommandLine.Option(names = {"--id", "-i"})
  private int expenseId;

  @CommandLine.Option(names = {"--description", "-d"})
  private String description;

  @CommandLine.Option(names = {"--amount", "-a"})
  private int amount;


  @Override
  public Integer call() throws Exception {
    expenseManager.updateExpense(expenseId, description, amount);
    expenseManager.saveToStore();
    return 0;
  }


  public Update(ExpenseManager expenseManager) {
    this.expenseManager = expenseManager;
  }
}
