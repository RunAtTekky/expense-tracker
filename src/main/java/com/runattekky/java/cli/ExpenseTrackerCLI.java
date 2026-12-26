package com.runattekky.java.cli;

import com.runattekky.java.service.ExpenseManager;
import com.runattekky.java.service.ExpenseManagerImpl;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(name = "expense-tracker")
public class ExpenseTrackerCLI implements Callable<Integer> {

  @Override
  public Integer call() throws Exception {
    return 0;
  }

  static void main(String[] args) {
    ExpenseManager expenseManager = new ExpenseManagerImpl();
    CommandLine cmd = new CommandLine(new ExpenseTrackerCLI());
    cmd.addSubcommand(new Add(expenseManager));
    cmd.addSubcommand(new Update(expenseManager));
    cmd.addSubcommand(new Delete(expenseManager));
    cmd.addSubcommand(new Summary(expenseManager));
    cmd.addSubcommand(new List(expenseManager));

    int exitCode = cmd.execute(args);
    System.exit(exitCode);
  }
}
