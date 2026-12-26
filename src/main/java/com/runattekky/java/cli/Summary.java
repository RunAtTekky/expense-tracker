package com.runattekky.java.cli;

import com.runattekky.java.service.ExpenseManager;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(name = "summary")
public class Summary implements Callable<Integer> {
  private final ExpenseManager expenseManager;

  @CommandLine.Option(names = {"--month", "-m"})
  private Integer month;

  @Override
  public Integer call() throws Exception {
    String summary = month == null
            ? expenseManager.summary()
            : expenseManager.summary(month);
    System.out.println(summary);
    expenseManager.saveToStore();
    return 0;
  }

  public Summary(ExpenseManager expenseManager) {
    this.expenseManager = expenseManager;
  }
}
