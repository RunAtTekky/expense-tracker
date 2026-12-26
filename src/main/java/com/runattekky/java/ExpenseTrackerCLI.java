package com.runattekky.java;

import com.runattekky.java.entity.Expense;
import com.runattekky.java.service.ExpenseManager;
import com.runattekky.java.service.ExpenseManagerImpl;

import java.util.List;

public class ExpenseTrackerCLI {
  static void main() {
    ExpenseManager expenseManager = new ExpenseManagerImpl();

    expenseManager.addExpense("Lunch", 20);
    expenseManager.addExpense("Dinner", 10);

    var list = expenseManager.listExpenses();
    prettyPrint(list);

    System.out.println(expenseManager.summary());
    System.out.println(expenseManager.summary(12));

    expenseManager.saveToStore();
  }

  static void prettyPrint(List<Expense> list) {
    System.out.println("# ID\tDate\t\tDescription\t\tAmount");
    list.forEach(System.out::println);
  }
}
