package com.runattekky.java.cli;

import com.runattekky.java.service.ExpenseManager;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(name = "delete")
public class Delete implements Callable<Integer> {
  private final ExpenseManager expenseManager;

  @CommandLine.Option(names = {"--id", "-i"}, required = true)
  private int expenseId;

  @Override
  public Integer call() throws Exception {
    expenseManager.deleteExpense(expenseId);
    expenseManager.saveToStore();
    return 0;
  }

  public Delete(ExpenseManager expenseManager) {
    this.expenseManager = expenseManager;
  }
}
