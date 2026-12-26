package com.runattekky.java.cli;

import com.runattekky.java.service.ExpenseManager;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(name = "update")
public class Update implements Callable<Integer> {
  private final ExpenseManager expenseManager;

  @CommandLine.Option(names = {"--id", "-i"}, required = true)
  private Integer expenseId;

  @CommandLine.Spec
  private static CommandLine.Model.CommandSpec spec;

  static class Changes {
    @CommandLine.Option(names = {"--description", "-d"})
    private String description;

    private Integer amount;


    @CommandLine.Option(names = {"--amount", "-a"})
    void setAmount(Integer amount) {
      if (amount <= 0) {
        throw new CommandLine.ParameterException(spec.commandLine(),
                "Amount must be positive, but was " + amount);
      }
      this.amount = amount;
    }
  }

  @CommandLine.ArgGroup(exclusive = false, multiplicity = "1")
  private Changes changes;

  @Override
  public Integer call() throws Exception {
    expenseManager.updateExpense(expenseId, changes.description, changes.amount);
    expenseManager.saveToStore();
    return 0;
  }


  public Update(ExpenseManager expenseManager) {
    this.expenseManager = expenseManager;
  }
}
