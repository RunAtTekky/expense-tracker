package com.runattekky.java.cli;

import com.runattekky.java.service.ExpenseManager;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(name = "list")
public class List implements Callable<Integer> {
  private final ExpenseManager expenseManager;

  @Override
  public Integer call() throws Exception {
    var list = expenseManager.listExpenses();
    list.forEach(System.err::println);
    return 0;
  }

  public List(ExpenseManager expenseManager) {
    this.expenseManager = expenseManager;
  }
}
